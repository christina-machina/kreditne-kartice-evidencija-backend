package org.rba.kreditnekartice.evidencije.service.statuskartice;

import org.rba.kreditnekartice.evidencije.model.StatusKartice;

public interface StatusKarticeService {
  StatusKartice dohvati(Long id);

  StatusKartice dohvatiZaSifru(String sifra);
}
