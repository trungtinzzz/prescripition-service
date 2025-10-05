package com.medhub.prescriptsvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class PrescriptSvcApplication {

  public static void main(String[] args) {
    SpringApplication.run(PrescriptSvcApplication.class, args);
  }

}
