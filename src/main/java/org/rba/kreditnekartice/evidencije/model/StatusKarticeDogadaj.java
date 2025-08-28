package org.rba.kreditnekartice.evidencije.model;

import java.util.UUID;

public record StatusKarticeDogadaj(
    UUID uuid,
    String vrijemeDogadaja,
    String statusSifra,
    String statusOpis,
    String sifraDogadaja) {}
