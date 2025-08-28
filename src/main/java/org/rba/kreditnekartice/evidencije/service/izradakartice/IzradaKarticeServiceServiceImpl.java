package org.rba.kreditnekartice.evidencije.service.izradakartice;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.rba.kreditnekartice.evidencije.config.AppProperties;
import org.rba.kreditnekartice.evidencije.request.IzradaKarticeRequest;
import org.rba.kreditnekartice.evidencije.response.GreskaResponse;
import org.rba.kreditnekartice.evidencije.response.IzradaKarticeResponse;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

@Service
public class IzradaKarticeServiceServiceImpl implements IzradaKarticeService {
  private static final Logger log = LoggerFactory.getLogger(IzradaKarticeServiceServiceImpl.class);

  private final RestTemplate restTemplate;
  private final AppProperties appProperties;

  public IzradaKarticeServiceServiceImpl(RestTemplateBuilder builder, AppProperties appProperties) {
    this.restTemplate = builder.build();
    this.appProperties = appProperties;
  }

  public IzradaKarticeResponse posaljiZahtjev(KlijentResponse klijent) {
    IzradaKarticeRequest request =
        new IzradaKarticeRequest(
            klijent.getIme(),
            klijent.getPrezime(),
            klijent.getStatusKartice().opis(),
            klijent.getOib());

    String url = appProperties.servisi().izradaKarticaServiceUrl();

    try {
      var response = restTemplate.postForEntity(url, request, IzradaKarticeResponse.class);
      return response.getBody();
    } catch (HttpClientErrorException | HttpServerErrorException e) {
      String responseBody = e.getResponseBodyAsString();
      try {
        ObjectMapper mapper = new ObjectMapper();
        GreskaResponse errorResponse = mapper.readValue(responseBody, GreskaResponse.class);
        log.error(
            "Greška prilikom izrade kartice: {} - {}",
            errorResponse.code(),
            errorResponse.description());
        return null;
      } catch (Exception ex) {
        log.error("Neuspjelo parsiranje greške: {}", responseBody, ex);
        throw e;
      }
    } catch (ResourceAccessException e) {
      log.error("Problem s pristupom API-ju: {}", e.getMessage(), e);
      throw e;
    }
  }
}
