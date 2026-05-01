-- Punkt 1 (Ein Index anlegen)
-- select * from arbeitszeit;
create index index_arbeitzeit_mitarbeiter
on arbeitszeit(mitarbeiterid);

-- Punkt 2 (Ein Index auf zwei spalten anlegen, dann Index entfernen)
-- select * from kreditinstitutneu;
create index index_plazort
on kreditinstitutneu(plz, ort);
-- Index entfernen
drop index index_arbeitzeit_mitarbeiter on arbeitszeit;
drop index index_plazort on kreditinstitutneu;