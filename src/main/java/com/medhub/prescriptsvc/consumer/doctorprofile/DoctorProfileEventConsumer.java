package com.medhub.prescriptsvc.consumer.doctorprofile;

import com.medhub.prescriptsvc.consumer.BaseEventConsumer;
import com.medhub.prescriptsvc.producer.MessageProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Log4j2
@RequiredArgsConstructor
@Component("prescript-doctor-profile-event-consumer")
public class DoctorProfileEventConsumer implements BaseEventConsumer {

  @Value("${spring.cloud.name.rabbit.queue.doctor-profile-queue}")
  private String queueName;

  @Value("${spring.cloud.name.kafka.topic.doctor-profile-topic}")
  private String topicName;

  private final MessageProducer messageProducer;

  @Override
  public void accept(Message<String> event) {
    try {
      messageProducer.sendMessage("prescript-doctor-profile-queue-out-0", event.getPayload());
      ack(event);
      log.info("Received event from topic: {}", topicName);
    } catch (Exception e) {
      log.error("Error processing event from {}: {}", topicName, e.getMessage(), e);
      throw e;
    }
  }
}
