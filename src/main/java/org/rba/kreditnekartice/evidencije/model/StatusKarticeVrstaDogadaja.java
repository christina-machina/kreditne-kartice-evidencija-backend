package org.rba.kreditnekartice.evidencije.model;

public enum StatusKarticeVrstaDogadaja {
  NOVI_STATUS("01"),
  PROMJENA_STATUSA("02");

  private final String sifra;

  StatusKarticeVrstaDogadaja(String sifra) {
    this.sifra = sifra;
  }

  public String getSifra() {
    return sifra;
  }

  public boolean sifraEquals(String sifra) {
    return getSifra().equals(sifra);
  }
}
