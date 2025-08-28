package org.rba.kreditnekartice.evidencije.service.klijent;

import org.rba.kreditnekartice.evidencije.request.KlijentRequest;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;
import org.rba.kreditnekartice.evidencije.response.OsnovniResponse;

public interface KlijentService {
  OsnovniResponse kreiraj(KlijentRequest request);

  KlijentResponse pretrazi(String oib);

  OsnovniResponse obrisi(String oib);
}
