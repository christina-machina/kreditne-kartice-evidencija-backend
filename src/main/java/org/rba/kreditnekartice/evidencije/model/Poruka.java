package org.rba.kreditnekartice.evidencije.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_EMPTY)
public record Poruka(TipPoruke tip, String opis, String sifra) {
  public static Poruka greska(String opis, String referenca) {
    return new Poruka(TipPoruke.GRESKA, opis, referenca);
  }

  public static Poruka greska(String opis) {
    return new Poruka(TipPoruke.GRESKA, opis, null);
  }

  public static Poruka uspjeh(String opis) {
    return new Poruka(TipPoruke.USPJEH, opis, null);
  }
}
