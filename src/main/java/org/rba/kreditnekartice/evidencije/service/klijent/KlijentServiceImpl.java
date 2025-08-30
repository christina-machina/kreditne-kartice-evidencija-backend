package org.rba.kreditnekartice.evidencije.service.klijent;

import static org.rba.kreditnekartice.evidencije.common.Mapper.mapToKlijent;
import static org.rba.kreditnekartice.evidencije.common.Mapper.mapToKlijentResponse;
import static org.rba.kreditnekartice.evidencije.common.Validator.validirajKlijenta;
import static org.rba.kreditnekartice.evidencije.common.Validator.validirajOib;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.rba.kreditnekartice.evidencije.model.Poruka;
import org.rba.kreditnekartice.evidencije.model.VrstaPoruke;
import org.rba.kreditnekartice.evidencije.repository.KlijentRepository;
import org.rba.kreditnekartice.evidencije.request.KlijentRequest;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;
import org.rba.kreditnekartice.evidencije.response.OsnovniResponse;
import org.rba.kreditnekartice.evidencije.service.izradakartice.IzradaKarticeService;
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
  private final IzradaKarticeService izradaKarticeService;

  public KlijentServiceImpl(
      StatusKarticeService statusKarticeService,
      KlijentRepository klijentRepository,
      IzradaKarticeService izradaKarticeService) {
    this.statusKarticeService = statusKarticeService;
    this.klijentRepository = klijentRepository;
    this.izradaKarticeService = izradaKarticeService;
  }

  @Override
  public OsnovniResponse kreiraj(KlijentRequest request) {
    List<Poruka> poruke = new ArrayList<>();
    var klijentBaza = klijentRepository.pretraziZaoib(request.oib());
    validirajKlijenta(request, klijentBaza, poruke);
    if (!poruke.isEmpty()) {
      return new OsnovniResponse(poruke);
    }

    var statusKartice = statusKarticeService.dohvatiZaSifru(request.statusKarticeSifra());
    var klijent = mapToKlijent(request, statusKartice);
    klijentRepository.kreiraj(klijent);
    log.info("Uspješno kreiran klijent s OIB: {}", klijent.getOib());

    return new OsnovniResponse(Poruka.uspjeh(VrstaPoruke.KREIRANJE_USPJEH.getOpis()));
  }

  @Override
  public KlijentResponse pretrazi(String oib) {
    List<Poruka> poruke = new ArrayList<>();
    validirajOib(oib, poruke);
    if (!poruke.isEmpty()) {
      return new KlijentResponse(poruke);
    }

    var klijent = klijentRepository.pretraziZaoib(oib);
    if (klijent == null) {
      return new KlijentResponse(
          Collections.singletonList(Poruka.greska(VrstaPoruke.NEMA_REZULTATA.getOpis())));
    }

    var statusKartice = statusKarticeService.dohvati(klijent.getStatusKarticeId());
    var klijentResponse = mapToKlijentResponse(klijent, statusKartice);

    try {
      var izradaKarticeResponse = izradaKarticeService.posaljiZahtjev(klijentResponse);
      // ako uspješan odgovor vraća odgovarajuću poruku
      klijentResponse.getPoruke().add(Poruka.uspjeh(izradaKarticeResponse.message()));
    } catch (Exception e) {
      // hvatanje iznimke jer servis ne radi pa da bi se moglo nesto prikazati na frontendu
      log.error("Greška prilikom izdavanja kartice", e);
    }

    return klijentResponse;
  }

  @Override
  public OsnovniResponse obrisi(String oib) {
    klijentRepository.obrisiZaOib(oib);
    log.info("Uspješno obrisan klijent s OIB: {}", oib);
    return new OsnovniResponse(Poruka.uspjeh(VrstaPoruke.BRISANJE_USPJEH.getOpis()));
  }
}
