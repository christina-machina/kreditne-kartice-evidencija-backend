package org.rba.kreditnekartice.evidencije.service.statuskartice;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.header.Headers;
import org.rba.kreditnekartice.evidencije.model.StatusKarticeDogadaj;
import org.rba.kreditnekartice.evidencije.model.StatusKarticeVrstaDogadaja;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class StatusKarticeObradaPromjenaServiceImpl implements StatusKarticeObradaPromjenaService {
  private static final Logger log =
      LoggerFactory.getLogger(StatusKarticeObradaPromjenaServiceImpl.class);

  private final StatusKarticeService statusKarticeService;
  private final ObjectMapper objectMapper;

  public StatusKarticeObradaPromjenaServiceImpl(
      StatusKarticeService statusKarticeService, ObjectMapper objectMapper) {
    this.statusKarticeService = statusKarticeService;
    this.objectMapper = objectMapper;
  }

  @Override
  public void obradi(String promjenaJson, Headers zaglavlje) throws JsonProcessingException {
    StatusKarticeDogadaj dogadaj = objectMapper.readValue(promjenaJson, StatusKarticeDogadaj.class);
    var sifraPromjene = dogadaj.sifraDogadaja();

    if (sifraPromjene == null) {
      log.debug("Nije moguće odrediti šifru promjene");
      return;
    }

    if (StatusKarticeVrstaDogadaja.NOVI_STATUS.sifraEquals(sifraPromjene)) {
      obradiNoviStatusKartice(dogadaj);
    } else if (StatusKarticeVrstaDogadaja.PROMJENA_STATUSA.sifraEquals(sifraPromjene)) {
      obradiPostojeciStatusKartice(dogadaj);
    } else {
      log.debug("Vrsta događaja nije od interesa {}", sifraPromjene);
    }
  }

  private void obradiPostojeciStatusKartice(StatusKarticeDogadaj dogadaj) {
    statusKarticeService.promijeni(dogadaj);
  }

  private void obradiNoviStatusKartice(StatusKarticeDogadaj dogadaj) {
    statusKarticeService.kreiraj(dogadaj);
  }
}
