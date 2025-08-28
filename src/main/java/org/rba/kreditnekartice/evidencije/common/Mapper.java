package org.rba.kreditnekartice.evidencije.common;

import static org.rba.kreditnekartice.evidencije.common.Konstante.KORISNIK_ID;

import java.time.LocalDateTime;
import org.rba.kreditnekartice.evidencije.model.Klijent;
import org.rba.kreditnekartice.evidencije.model.StatusKartice;
import org.rba.kreditnekartice.evidencije.request.KlijentRequest;

public final class Mapper {
  private Mapper() {}

  public static Klijent mapToKlijent(KlijentRequest request, StatusKartice statusKartice) {
    var vrijemeUnosa = LocalDateTime.now();
    return new Klijent(
        request.oib(),
        request.ime(),
        request.prezime(),
        statusKartice.getId(),
        vrijemeUnosa,
        vrijemeUnosa,
        KORISNIK_ID);
  }
}
