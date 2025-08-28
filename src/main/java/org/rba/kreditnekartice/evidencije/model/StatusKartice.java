package org.rba.kreditnekartice.evidencije.model;

import java.time.LocalDateTime;

public class StatusKartice {
  private Long id;
  private String sifra;
  private String opis;
  private LocalDateTime vrijemeUnosa;
  private LocalDateTime vrijemePromjene;
  private Long korisnikId;

  public Long getId() {
    return id;
  }

  public String getSifra() {
    return sifra;
  }

  public String getOpis() {
    return opis;
  }
}
