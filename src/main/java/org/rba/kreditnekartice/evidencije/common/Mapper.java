package org.rba.kreditnekartice.evidencije.common;

import static org.rba.kreditnekartice.evidencije.common.Konstante.KORISNIK_ID;

import java.time.LocalDateTime;
import java.util.ArrayList;
import org.rba.kreditnekartice.evidencije.model.Klijent;
import org.rba.kreditnekartice.evidencije.model.SifraOpis;
import org.rba.kreditnekartice.evidencije.model.StatusKartice;
import org.rba.kreditnekartice.evidencije.model.StatusKarticeDogadaj;
import org.rba.kreditnekartice.evidencije.request.KlijentRequest;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;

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

  public static KlijentResponse mapToKlijentResponse(Klijent klijent, StatusKartice statusKartice) {
    return new KlijentResponse(
        klijent.getId(),
        klijent.getOib(),
        klijent.getIme(),
        klijent.getPrezime(),
        new SifraOpis(statusKartice.getSifra(), statusKartice.getOpis()),
        new ArrayList<>());
  }

  public static StatusKartice mapToStatusKartice(StatusKarticeDogadaj dogadaj) {
    var vrijemePromjene = LocalDateTime.now();
    return new StatusKartice(
        dogadaj.statusSifra(), dogadaj.statusOpis(), vrijemePromjene, vrijemePromjene, KORISNIK_ID);
  }

  public static void mapToStatusKartice(StatusKarticeDogadaj dogadaj, StatusKartice postojeci) {
    postojeci.setOpis(dogadaj.statusOpis());
    postojeci.setVrijemePromjene(LocalDateTime.now());
    postojeci.setKorisnikId(KORISNIK_ID);
  }

  public static SifraOpis mapToSifraOpis(StatusKartice statusKartice) {
    return new SifraOpis(statusKartice.getSifra(), statusKartice.getOpis());
  }
}
