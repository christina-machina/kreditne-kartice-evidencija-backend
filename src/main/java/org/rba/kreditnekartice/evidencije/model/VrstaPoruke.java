package org.rba.kreditnekartice.evidencije.model;

public enum VrstaPoruke {
  USPJESNO_KREIRAN_KLIJENT("Uspješno kreiran novi klijent"),
  PODATAK_OBAVEZAN("Podatak je obavezan"),
  NEISPRAVNA_DULJINA_OIB("OIB nije ispravne duljine"),
  NEMA_REZULTATA("Nema rezultata za zadane kriterije pretrage");

  private String opis;

  VrstaPoruke(String opis) {
    this.opis = opis;
  }

  public String getOpis() {
    return opis;
  }
}
