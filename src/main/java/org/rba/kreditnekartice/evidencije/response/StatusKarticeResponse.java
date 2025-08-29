package org.rba.kreditnekartice.evidencije.response;

import java.util.List;
import org.rba.kreditnekartice.evidencije.model.SifraOpis;

public record StatusKarticeResponse(List<SifraOpis> statusi) {}
