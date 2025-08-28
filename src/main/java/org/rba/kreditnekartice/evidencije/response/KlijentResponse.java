package org.rba.kreditnekartice.evidencije.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;
import org.rba.kreditnekartice.evidencije.model.Poruka;
import org.rba.kreditnekartice.evidencije.model.SifraOpis;

@JsonInclude(Include.NON_EMPTY)
public class KlijentResponse extends OsnovniResponse {
  private Long id;
  private String oib;
  private String ime;
  private String prezime;
  private SifraOpis statusKartice;

  public KlijentResponse(List<Poruka> poruke) {
    super(poruke);
  }

  public KlijentResponse(
      Long id,
      String oib,
      String ime,
      String prezime,
      SifraOpis statusKartice,
      List<Poruka> poruke) {
    super(poruke);
    this.id = id;
    this.oib = oib;
    this.ime = ime;
    this.prezime = prezime;
    this.statusKartice = statusKartice;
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

  public SifraOpis getStatusKartice() {
    return statusKartice;
  }
}
