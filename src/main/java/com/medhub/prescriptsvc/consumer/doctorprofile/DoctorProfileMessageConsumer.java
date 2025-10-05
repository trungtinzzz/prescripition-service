package com.medhub.prescriptsvc.consumer.doctorprofile;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.medhub.prescriptsvc.consumer.BaseMessageConsumer;
import com.medhub.prescriptsvc.domain.mapper.DoctorProfileMapper;
import com.medhub.prescriptsvc.event.DoctorProfileEvent;
import com.medhub.prescriptsvc.event.DoctorProfileEventType;
import com.medhub.prescriptsvc.event.Event;
import com.medhub.prescriptsvc.repository.DoctorProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Log4j2
@RequiredArgsConstructor
@Component("prescript-doctor-profile-message-consumer")
public class DoctorProfileMessageConsumer extends BaseMessageConsumer<Event<DoctorProfileEvent>> {

  @Value("${spring.cloud.name.rabbit.queue.doctor-profile-queue}")
  private String queueName;

  private final JavaType javaType = TypeFactory.defaultInstance().constructParametricType(Event.class, DoctorProfileEvent.class);

  private final DoctorProfileRepository doctorProfileRepository;

  private final DoctorProfileMapper doctorProfileMapper;

  @Override
  protected void processMessage(Event<DoctorProfileEvent> payload, Message<String> message) {
    log.info("Processing message from {} with id {}", getQueueName(), payload.getEventId());

    processDoctorProfileEvent(payload);

    log.info("Finished processing message from {} with id: {}", getQueueName(), payload.getEventId());
  }

  @Override
  protected String getQueueName() {
    return queueName;
  }

  @Override
  protected JavaType getMessageType() {
    return javaType;
  }

  private void processDoctorProfileEvent(Event<DoctorProfileEvent> event) {
    var profileData = event.getData();
    if (event.getEventType().equals(DoctorProfileEventType.DOCTOR_PROFILE_CREATED.toString())) {
      doctorProfileRepository.save(doctorProfileMapper.toDoctorProfileEntity(profileData));
    } else if (event.getEventType().equals(DoctorProfileEventType.DOCTOR_PROFILE_UPDATED.toString())) {
      if (!doctorProfileRepository.existsById(profileData.getId())) {
        log.error("Doctor profile id {} does not exist", profileData.getId());
        return;
      }

      doctorProfileRepository.save(doctorProfileMapper.toDoctorProfileEntity(profileData));
    } else {
      log.error("doctor-profile-event with type {} is not supported", event.getEventType());
    }
  }
}
