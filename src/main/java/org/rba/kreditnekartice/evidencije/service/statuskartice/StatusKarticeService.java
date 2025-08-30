package org.rba.kreditnekartice.evidencije.service.statuskartice;

import org.rba.kreditnekartice.evidencije.model.StatusKartice;
import org.rba.kreditnekartice.evidencije.model.StatusKarticeDogadaj;
import org.rba.kreditnekartice.evidencije.response.StatusKarticeResponse;

public interface StatusKarticeService {
  StatusKartice dohvati(Long id);

  StatusKartice dohvatiZaSifru(String sifra);

  void kreiraj(StatusKarticeDogadaj dogadaj);

  void promijeni(StatusKarticeDogadaj dogadaj);

  StatusKarticeResponse dohvatiIzbornik();
}
