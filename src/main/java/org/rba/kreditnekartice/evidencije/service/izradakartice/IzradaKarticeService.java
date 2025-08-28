package org.rba.kreditnekartice.evidencije.service.izradakartice;

import org.rba.kreditnekartice.evidencije.response.IzradaKarticeResponse;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;

public interface IzradaKarticeService {
  IzradaKarticeResponse posaljiZahtjev(KlijentResponse klijent);
}
