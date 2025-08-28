package org.rba.kreditnekartice.evidencije.model;

import java.time.LocalDateTime;

public class StatusKartice {
  private Long id;
  private String sifra;
  private String opis;
  private LocalDateTime vrijemeUnosa;
  private LocalDateTime vrijemePromjene;
  private Long korisnikId;

  public StatusKartice() {}

  public StatusKartice(
      String sifra,
      String opis,
      LocalDateTime vrijemeUnosa,
      LocalDateTime vrijemePromjene,
      Long korisnikId) {
    this.sifra = sifra;
    this.opis = opis;
    this.vrijemeUnosa = vrijemeUnosa;
    this.vrijemePromjene = vrijemePromjene;
    this.korisnikId = korisnikId;
  }

  public Long getId() {
    return id;
  }

  public String getSifra() {
    return sifra;
  }

  public String getOpis() {
    return opis;
  }

  public void setOpis(String opis) {
    this.opis = opis;
  }

  public void setVrijemePromjene(LocalDateTime vrijemePromjene) {
    this.vrijemePromjene = vrijemePromjene;
  }

  public void setKorisnikId(Long korisnikId) {
    this.korisnikId = korisnikId;
  }
}
