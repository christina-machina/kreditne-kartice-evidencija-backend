package org.rba.kreditnekartice.evidencije.service.izradakartice;

import org.rba.kreditnekartice.evidencije.response.KlijentResponse;

public interface IzradaKarticeService {
  String posaljiZahtjev(KlijentResponse klijent);
}
