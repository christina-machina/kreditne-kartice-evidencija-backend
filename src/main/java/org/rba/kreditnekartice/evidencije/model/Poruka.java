package org.rba.kreditnekartice.evidencije.model;

public record Poruka(TipPoruke tip, String opis, String sifra) {
  public static Poruka greska(String opis, String referenca) {
    return new Poruka(TipPoruke.GRESKA, opis, referenca);
  }

  public static Poruka uspjeh(String opis) {
    return new Poruka(TipPoruke.USPJEH, opis, null);
  }
}
