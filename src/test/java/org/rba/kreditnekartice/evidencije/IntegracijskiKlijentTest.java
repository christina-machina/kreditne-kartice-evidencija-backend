package org.rba.kreditnekartice.evidencije;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockserver.client.MockServerClient;
import org.mockserver.model.MediaType;
import org.rba.kreditnekartice.evidencije.model.Klijent;
import org.rba.kreditnekartice.evidencije.model.Poruka;
import org.rba.kreditnekartice.evidencije.model.SifraOpis;
import org.rba.kreditnekartice.evidencije.repository.KlijentRepository;
import org.rba.kreditnekartice.evidencije.request.IzradaKarticeRequest;
import org.rba.kreditnekartice.evidencije.request.KlijentRequest;
import org.rba.kreditnekartice.evidencije.response.IzradaKarticeResponse;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.MockServerContainer;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockserver.model.HttpRequest.request;
import static org.mockserver.model.HttpResponse.response;

@SpringBootTest
@Testcontainers
@AutoConfigureMockMvc
public class IntegracijskiKlijentTest {

  @Container
  public static MockServerContainer mockServer =
      new MockServerContainer(DockerImageName.parse("mockserver/mockserver"));

  @Container
  static PostgreSQLContainer postgresql =
      new PostgreSQLContainer(DockerImageName.parse("postgres:16-alpine"));

  @Autowired ObjectMapper objectMapper;
  @Autowired private MockMvc mockMvc;
  @Autowired private KlijentRepository klijentRepository;

  private static MockServerClient mockServerClient;

  @DynamicPropertySource
  static void overrideProperties(DynamicPropertyRegistry registry) {
    registry.add(
        "app.servisi.izrada-kartica-service-url", () -> mockServer.getEndpoint() + "/post");
    registry.add("spring.datasource.url", postgresql::getJdbcUrl);
    registry.add("spring.datasource.username", postgresql::getUsername);
    registry.add("spring.datasource.password", postgresql::getPassword);
    mockServerClient = new MockServerClient(mockServer.getHost(), mockServer.getServerPort());
  }

  @Test
  public void pretraziKlijentaPoOibu() throws Exception {

    IzradaKarticeRequest request =
        new IzradaKarticeRequest("Ivan", "Knežević", "Odobreno", "54147841221");
    KlijentResponse response =
        new KlijentResponse(
            1L,
            "54147841221",
            "Ivan",
            "Knežević",
            new SifraOpis("1", "Odobreno"),
            List.of(Poruka.uspjeh("NekAporuka")));

    mockServerClient
        .when(
            request()
                .withMethod("POST")
                .withPath("/post")
                .withBody(objectMapper.writeValueAsString(request)))
        .respond(
            response()
                .withStatusCode(200)
                .withContentType(MediaType.APPLICATION_JSON)
                .withBody(
                    objectMapper.writeValueAsString(new IzradaKarticeResponse("NekAporuka"))));

    mockMvc
        .perform(get("/api/klijenti/54147841221"))
        .andExpect(status().isOk())
        .andExpect(content().json(objectMapper.writeValueAsString(response)));
  }

  @Test
  public void kreirajNovogKorisnika() throws Exception {
    KlijentRequest klijent = new KlijentRequest("12345678901", "Ivan", "Ivić", "1");
    mockMvc
        .perform(
            post("/api/klijenti")
                .contentType(MediaType.APPLICATION_JSON.toString())
                .content(objectMapper.writeValueAsString(klijent)))
        .andExpect(status().isOk());

    Assertions.assertNotNull(klijentRepository.pretraziZaoib("12345678901"));
  }

  @Test
  public void obrisiKorisnika() throws Exception {
    KlijentRequest klijentRequest = new KlijentRequest("12345678909", "Ivan", "Ivić", "1");
    Klijent klijent =
        new Klijent(
            klijentRequest.oib(),
            klijentRequest.ime(),
            klijentRequest.prezime(),
            Long.parseLong(klijentRequest.statusKarticeSifra()),
            LocalDateTime.now(),
            LocalDateTime.now(),
            999L);
    klijentRepository.kreiraj(klijent);
    mockMvc.perform(delete("/api/klijenti/12345678909")).andExpect(status().isOk());

    Assertions.assertNull(klijentRepository.pretraziZaoib("12345678909"));
  }
}
