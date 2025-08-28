package org.rba.kreditnekartice.evidencije.response;

import java.util.List;
import org.rba.kreditnekartice.evidencije.model.Poruka;
import org.rba.kreditnekartice.evidencije.model.SifraOpis;

public class KlijentResponse extends OsnovniResponse {
  private Long id;
  private String oib;
  private String ime;
  private String prezime;
  private SifraOpis statusKartice;


  public KlijentResponse(List<Poruka> poruke) {
    super(poruke);
  }
}
