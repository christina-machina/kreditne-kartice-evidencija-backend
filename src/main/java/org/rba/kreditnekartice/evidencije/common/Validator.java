package org.rba.kreditnekartice.evidencije.common;

import java.util.List;
import org.rba.kreditnekartice.evidencije.model.Klijent;
import org.rba.kreditnekartice.evidencije.model.Poruka;
import org.rba.kreditnekartice.evidencije.model.VrstaPoruke;
import org.rba.kreditnekartice.evidencije.request.KlijentRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

@Component
public class Validator {

  public static final String OIB = "oib";
  public static final String IME = "ime";
  public static final String PREZIME = "prezime";
  public static final String STATUS_KARTICE_SIFRA = "statusKarticeSifra";

  private Validator() {}

  public static void validirajKlijenta(
      KlijentRequest request, Klijent klijent, List<Poruka> poruke) {
    if (klijent != null) {
      poruke.add(Poruka.greska(VrstaPoruke.DUPLI_ZAPIS.getOpis(), OIB));
    }
    validirajOib(request.oib(), poruke);

    if (ObjectUtils.isEmpty(request.ime())) {
      poruke.add(Poruka.greska(VrstaPoruke.PODATAK_OBAVEZAN.getOpis(), IME));
    }

    if (ObjectUtils.isEmpty(request.prezime())) {
      poruke.add(Poruka.greska(VrstaPoruke.PODATAK_OBAVEZAN.getOpis(), PREZIME));
    }
    if (ObjectUtils.isEmpty(request.statusKarticeSifra())) {
      poruke.add(Poruka.greska(VrstaPoruke.PODATAK_OBAVEZAN.getOpis(), STATUS_KARTICE_SIFRA));
    }
  }

  public static void validirajOib(String oib, List<Poruka> poruke) {
    if (ObjectUtils.isEmpty(oib)) {
      poruke.add(Poruka.greska(VrstaPoruke.PODATAK_OBAVEZAN.getOpis(), OIB));
    }

    if (!ObjectUtils.isEmpty(oib) && !oib.matches("\\d+")) {
      poruke.add(Poruka.greska(VrstaPoruke.FORMALNO_NEISPRAVAN_PODATAK.getOpis(), OIB));
    }

    if (!ObjectUtils.isEmpty(oib) && oib.length() != 11) {
      poruke.add(Poruka.greska(VrstaPoruke.NEISPRAVNA_DULJINA_OIB.getOpis(), OIB));
    }
  }
}
