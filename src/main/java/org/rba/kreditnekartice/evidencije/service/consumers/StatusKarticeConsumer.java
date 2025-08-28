package org.rba.kreditnekartice.evidencije.service.consumers;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.rba.kreditnekartice.evidencije.service.statuskartice.StatusKarticeObradaPromjenaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(value = "app.obrade.status-kartice-kafka-topic-enabled")
public class StatusKarticeConsumer {
  private static final Logger log = LoggerFactory.getLogger(StatusKarticeConsumer.class);

  private final StatusKarticeObradaPromjenaService statusKarticeObradaPromjenaService;

  public StatusKarticeConsumer(
      StatusKarticeObradaPromjenaService statusKarticeObradaPromjenaService) {
    this.statusKarticeObradaPromjenaService = statusKarticeObradaPromjenaService;
  }

  @KafkaListener(topics = "${app.obrade.status-kartice-kafka-topic}")
  public void reciveMessage(ConsumerRecord<String, String> kafkaRecord) {
    log.debug("Zaprimljen događaj, offset: {}", kafkaRecord.offset());
    try {
      statusKarticeObradaPromjenaService.obradi(kafkaRecord.value(), kafkaRecord.headers());
    } catch (Exception ex) {
      log.error("Greška kod obrade događaja: {}", kafkaRecord, ex);
    }
  }
}
