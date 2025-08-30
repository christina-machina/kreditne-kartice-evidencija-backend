package org.rba.kreditnekartice.evidencije;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.rba.kreditnekartice.evidencije.model.SifraOpis;
import org.rba.kreditnekartice.evidencije.response.StatusKarticeResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest
@Testcontainers
@AutoConfigureMockMvc
public class IntegracijskiStatusKarticeTest {
  @Container
  static PostgreSQLContainer postgresql =
      new PostgreSQLContainer(DockerImageName.parse("postgres:16-alpine"));

  @Autowired ObjectMapper objectMapper;
  @Autowired private MockMvc mockMvc;

  @DynamicPropertySource
  static void overrideProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgresql::getJdbcUrl);
    registry.add("spring.datasource.username", postgresql::getUsername);
    registry.add("spring.datasource.password", postgresql::getPassword);
  }

  @Test
  public void dohvatiStatusKartica() throws Exception {
    StatusKarticeResponse response =
        new StatusKarticeResponse(
            List.of(
                new SifraOpis("1", "Odobreno"),
                new SifraOpis("2", "Na čekanju"),
                new SifraOpis("3", "Odbijeno")));
    mockMvc
        .perform(get("/api/statusi-kartice/izbornik/statusi"))
        .andExpect(status().isOk())
        .andExpect(content().json(objectMapper.writeValueAsString(response)));
  }
}
