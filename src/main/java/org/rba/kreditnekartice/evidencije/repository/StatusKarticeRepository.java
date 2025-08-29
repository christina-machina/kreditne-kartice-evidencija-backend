package org.rba.kreditnekartice.evidencije.repository;

import java.util.List;
import org.rba.kreditnekartice.evidencije.model.StatusKartice;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusKarticeRepository {
  StatusKartice dohvati(Long id);

  StatusKartice dohvatiZaSifru(String sifra);

  void kreiraj(StatusKartice statusKartice);

  void promjeni(StatusKartice statusKartice);

  List<StatusKartice> dohvatiSve();
}
