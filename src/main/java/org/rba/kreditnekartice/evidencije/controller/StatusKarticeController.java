package org.rba.kreditnekartice.evidencije.controller;

import org.rba.kreditnekartice.evidencije.response.StatusKarticeResponse;
import org.rba.kreditnekartice.evidencije.service.statuskartice.StatusKarticeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/statusi-kartice")
public class StatusKarticeController {
  private final StatusKarticeService statusKarticeService;

  public StatusKarticeController(StatusKarticeService statusKarticeService) {
    this.statusKarticeService = statusKarticeService;
  }

  @GetMapping("/izbornik/statusi")
  public StatusKarticeResponse dohvatiIzbornikStatusa() {
    return statusKarticeService.dohvatiIzbornik();
  }
}
