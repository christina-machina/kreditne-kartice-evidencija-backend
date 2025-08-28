package org.rba.kreditnekartice.evidencije.model;

import java.time.LocalDateTime;

public class Klijent {
  private Long id;
  private String oib;
  private String ime;
  private String prezime;
  private Long statusKarticeId;
  private LocalDateTime vrijemeUnosa;
  private LocalDateTime vrijemePromjene;
  private Long korisnikId;

  public Klijent() {}

  public Klijent(
      String oib,
      String ime,
      String prezime,
      Long statusKarticeId,
      LocalDateTime vrijemeUnosa,
      LocalDateTime vrijemePromjene,
      Long korisnikId) {
    this.oib = oib;
    this.ime = ime;
    this.prezime = prezime;
    this.statusKarticeId = statusKarticeId;
    this.vrijemeUnosa = vrijemeUnosa;
    this.vrijemePromjene = vrijemePromjene;
    this.korisnikId = korisnikId;
  }

  public Long getId() {
    return id;
  }

  public String getOib() {
    return oib;
  }

  public String getIme() {
    return ime;
  }

  public String getPrezime() {
    return prezime;
  }

  public Long getStatusKarticeId() {
    return statusKarticeId;
  }
}
