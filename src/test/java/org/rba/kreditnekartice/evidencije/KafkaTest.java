package org.rba.kreditnekartice.evidencije;

import static org.awaitility.Awaitility.await;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.rba.kreditnekartice.evidencije.model.StatusKarticeDogadaj;
import org.rba.kreditnekartice.evidencije.repository.StatusKarticeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.kafka.KafkaContainer;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest
@Testcontainers
public class KafkaTest {

  @Container static KafkaContainer kafka = new KafkaContainer("apache/kafka-native:3.8.0");

  @Container
  static PostgreSQLContainer postgresql =
      new PostgreSQLContainer(DockerImageName.parse("postgres:16-alpine"));

  @DynamicPropertySource
  static void overrideProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.kafka.bootstrap-servers", kafka::getBootstrapServers);
    registry.add("spring.datasource.url", postgresql::getJdbcUrl);
    registry.add("spring.datasource.username", postgresql::getUsername);
    registry.add("spring.datasource.password", postgresql::getPassword);
  }

  @Autowired private ObjectMapper objectMapper;
  @Autowired private KafkaTemplate<String, String> kafkaTemplate;
  @Autowired private StatusKarticeRepository statusKarticeRepository;

  @Test
  public void testKafka() throws JsonProcessingException {
    String topicName = "status-kartice-event-topic";
    StatusKarticeDogadaj status =
        new StatusKarticeDogadaj(
            UUID.randomUUID(), LocalDateTime.now().toString(), "4", "Testni status", "01");
    kafkaTemplate.send(topicName, objectMapper.writeValueAsString(status));

    await()
        .atMost(5, TimeUnit.SECONDS)
        .pollInterval(100, TimeUnit.MILLISECONDS)
        .until(() -> statusKarticeRepository.dohvatiZaSifru("4") != null);

    Assertions.assertThat(statusKarticeRepository.dohvatiZaSifru("4")).isNotNull();
  }
}
