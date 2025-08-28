package org.rba.kreditnekartice.evidencije.repository;

import org.rba.kreditnekartice.evidencije.model.Klijent;
import org.springframework.stereotype.Repository;

@Repository
public interface KlijentRepository {
  void kreiraj(Klijent klijent);

  Klijent pretraziZaoib(String oib);

  void obrisiZaOib(String oib);
}
