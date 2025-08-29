INSERT INTO STATUS_KARTICE (SIFRA, OPIS)
VALUES ('1', 'Odobreno'),
       ('2', 'Na čekanju'),
       ('3', 'Odbijeno');


INSERT INTO klijent (oib, ime, prezime, status_kartice_id)
SELECT '54147841221', 'Ivan', 'Knežević', id FROM status_kartice WHERE sifra = '1'
UNION ALL
SELECT '41225474133', 'Marko', 'Bioč', id FROM status_kartice WHERE sifra = '1'
UNION ALL
SELECT '88410214996', 'Milica', 'Ivanac', id FROM status_kartice WHERE sifra = '2'
UNION ALL
SELECT '11259550326', 'Mirko', 'Gradec', id FROM status_kartice WHERE sifra = '2'
UNION ALL
SELECT '01984996215', 'Snježana', 'Bačić', id FROM status_kartice WHERE sifra = '3';