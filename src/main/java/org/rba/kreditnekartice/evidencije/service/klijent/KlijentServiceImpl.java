package org.rba.kreditnekartice.evidencije.service.klijent;

import static org.rba.kreditnekartice.evidencije.common.Mapper.mapToKlijent;
import static org.rba.kreditnekartice.evidencije.common.Validator.validirajKlijenta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.rba.kreditnekartice.evidencije.model.Poruka;
import org.rba.kreditnekartice.evidencije.model.VrstaPoruke;
import org.rba.kreditnekartice.evidencije.repository.KlijentRepository;
import org.rba.kreditnekartice.evidencije.request.KlijentRequest;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;
import org.rba.kreditnekartice.evidencije.response.OsnovniResponse;
import org.rba.kreditnekartice.evidencije.service.statuskartice.StatusKarticeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class KlijentServiceImpl implements KlijentService {
  private static final Logger log = LoggerFactory.getLogger(KlijentServiceImpl.class);

  private final StatusKarticeService statusKarticeService;
  private final KlijentRepository klijentRepository;

  public KlijentServiceImpl(
      StatusKarticeService statusKarticeService, KlijentRepository klijentRepository) {
    this.statusKarticeService = statusKarticeService;
    this.klijentRepository = klijentRepository;
  }

  @Override
  public OsnovniResponse kreiraj(KlijentRequest request) {
    List<Poruka> poruke = new ArrayList<>();
    validirajKlijenta(request, poruke);
    if (!poruke.isEmpty()) {
      return new OsnovniResponse(poruke);
    }

    var statusKartice = statusKarticeService.dohvatiZaSifru(request.statusKarticeSifra());
    var klijent = mapToKlijent(request, statusKartice);
    klijentRepository.kreiraj(klijent);
    log.info("Uspješno kreiran novi klijent s id: {}", klijent.getId());

    return new OsnovniResponse(
        Collections.singletonList(Poruka.uspjeh(VrstaPoruke.USPJESNO_KREIRAN_KLIJENT.getOpis())));
  }

  @Override
  public KlijentResponse pretrazi(String oib) {
    return null;
  }

  @Override
  public OsnovniResponse obrisi(String oib) {
    return null;
  }
}
