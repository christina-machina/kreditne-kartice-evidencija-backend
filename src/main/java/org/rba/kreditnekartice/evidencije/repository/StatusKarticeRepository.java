package org.rba.kreditnekartice.evidencije.repository;

import org.rba.kreditnekartice.evidencije.model.StatusKartice;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusKarticeRepository {
  StatusKartice dohvatiZaSifru(String sifra);
}
