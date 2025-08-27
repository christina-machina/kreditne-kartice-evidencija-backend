package org.rba.kreditnekartice.evidencije;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.rba.kreditnekartice.evidencije.repository")
public class EvidencijeApplication {

  public static void main(String[] args) {
    SpringApplication.run(EvidencijeApplication.class, args);
  }

}
