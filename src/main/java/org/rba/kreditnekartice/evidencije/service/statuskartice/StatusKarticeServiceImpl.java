package org.rba.kreditnekartice.evidencije.service.statuskartice;

import org.rba.kreditnekartice.evidencije.model.StatusKartice;
import org.rba.kreditnekartice.evidencije.repository.StatusKarticeRepository;
import org.springframework.stereotype.Service;

@Service
public class StatusKarticeServiceImpl implements StatusKarticeService {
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
}
