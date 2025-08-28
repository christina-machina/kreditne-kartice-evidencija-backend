package org.rba.kreditnekartice.evidencije.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;
import org.rba.kreditnekartice.evidencije.model.Poruka;

public class OsnovniResponse {
  @JsonInclude(Include.NON_EMPTY)
  private List<Poruka> poruke;

  public OsnovniResponse(List<Poruka> poruke) {
    this.poruke = poruke;
  }

  public OsnovniResponse(Poruka poruka) {
    this.poruke = poruka != null ? List.of(poruka) : null;
  }

  public List<Poruka> getPoruke() {
    return poruke;
  }
}
