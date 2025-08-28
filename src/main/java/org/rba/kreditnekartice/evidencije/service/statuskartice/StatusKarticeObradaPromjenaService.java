package org.rba.kreditnekartice.evidencije.service.statuskartice;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.kafka.common.header.Headers;

public interface StatusKarticeObradaPromjenaService {

  void obradi(String promjenaJson, Headers zaglavlje) throws JsonProcessingException;
}
