package org.rba.kreditnekartice.evidencije.service.statuskartice;

import static org.rba.kreditnekartice.evidencije.common.Mapper.mapToStatusKartice;

import org.rba.kreditnekartice.evidencije.common.Mapper;
import org.rba.kreditnekartice.evidencije.model.StatusKartice;
import org.rba.kreditnekartice.evidencije.model.StatusKarticeDogadaj;
import org.rba.kreditnekartice.evidencije.repository.StatusKarticeRepository;
import org.rba.kreditnekartice.evidencije.response.StatusKarticeResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class StatusKarticeServiceImpl implements StatusKarticeService {
  private static final Logger log = LoggerFactory.getLogger(StatusKarticeServiceImpl.class);

  private final StatusKarticeRepository statusKarticeRepository;

  public StatusKarticeServiceImpl(StatusKarticeRepository statusKarticeRepository) {
    this.statusKarticeRepository = statusKarticeRepository;
  }

  @Override
  public StatusKartice dohvati(Long id) {
    if (id == null) {
      throw new IllegalArgumentException("Id statusa kartice je NULL. ");
    }
    return statusKarticeRepository.dohvati(id);
  }

  @Override
  public StatusKartice dohvatiZaSifru(String sifra) {
    if (sifra == null) {
      throw new IllegalArgumentException("Šifra statusa kartice je NULL. ");
    }
    return statusKarticeRepository.dohvatiZaSifru(sifra);
  }

  @Override
  public void kreiraj(StatusKarticeDogadaj dogadaj) {
    if (dogadaj == null) {
      throw new IllegalArgumentException("Nema događaja za kreiranje.");
    }

    var statusKartice = mapToStatusKartice(dogadaj);
    statusKarticeRepository.kreiraj(statusKartice);
    log.info("Kriran novi status kartice s id: {}", statusKartice.getId());
  }

  @Override
  public void promijeni(StatusKarticeDogadaj dogadaj) {
    if (dogadaj == null) {
      throw new IllegalArgumentException("Nema događaja za promjenu.");
    }

    var postojeci = statusKarticeRepository.dohvatiZaSifru(dogadaj.statusSifra());
    if (postojeci == null) {
      log.warn("Ne postoji statusa kartice za promjenu sa šifrom: {}", dogadaj.statusSifra());
      return;
    }

    mapToStatusKartice(dogadaj, postojeci);
    statusKarticeRepository.promjeni(postojeci);
    log.info("Promijenjen status kartice s id: {}", postojeci.getId());
  }

  @Override
  public StatusKarticeResponse dohvatiIzbornik() {
    var statusiKartice = statusKarticeRepository.dohvatiSve();
    var izbornik = statusiKartice.stream().map(Mapper::mapToSifraOpis).toList();
    return new StatusKarticeResponse(izbornik);
  }
}
