package org.rba.kreditnekartice.evidencije.model;

public enum VrstaPoruke {
  KREIRANJE_USPJEH("Klijent uspješno kreiran"),
  PODATAK_OBAVEZAN("Podatak je obavezan"),
  NEISPRAVNA_DULJINA_OIB("OIB nije ispravne duljine"),
  NEMA_REZULTATA("Nema rezultata za zadane kriterije pretrage"),
  DUPLI_ZAPIS("Postoji klijent s istim OIB-om"),
  BRISANJE_USPJEH("Klijent uspješno obrisan"),
  NEOCEKIVANA_GRESKA("Neočekivana greška"),
  FORMALNO_NEISPRAVAN_PODATAK("Podatak nije formalno ispravan");

  private String opis;

  VrstaPoruke(String opis) {
    this.opis = opis;
  }

  public String getOpis() {
    return opis;
  }
}
