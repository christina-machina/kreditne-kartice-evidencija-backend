package org.rba.kreditnekartice.evidencije.controller;

import org.rba.kreditnekartice.evidencije.request.KlijentRequest;
import org.rba.kreditnekartice.evidencije.response.KlijentResponse;
import org.rba.kreditnekartice.evidencije.response.OsnovniResponse;
import org.rba.kreditnekartice.evidencije.service.klijent.KlijentService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/klijenti")
public class KlijentController {
  private final KlijentService klijentService;

  public KlijentController(KlijentService klijentService) {
    this.klijentService = klijentService;
  }

  @PostMapping
  public OsnovniResponse kreiraj(@RequestBody KlijentRequest request) {
    return klijentService.kreiraj(request);
  }

  @GetMapping("/{oib}")
  public KlijentResponse pretrazi(@PathVariable String oib) {
    return klijentService.pretrazi(oib);
  }

  @DeleteMapping("/{oib}")
  public OsnovniResponse obrisi(@PathVariable String oib) {
    return klijentService.obrisi(oib);
  }
}
