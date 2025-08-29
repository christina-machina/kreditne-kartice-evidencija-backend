package org.rba.kreditnekartice.evidencije.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("app")
public record AppProperties(Obrade obrade, Servisi servisi, String corsOrigin) {

  public record Obrade(String statusKarticeKafkaTopic, boolean statusKarticeKafkaTopicEnabled) {}

  public record Servisi(String izradaKarticaServiceUrl) {}
}
