-- Punkt 1 (Eine View erstellen)
create view v_urlaub
as
select name, vorname, urlaubstage, urlaubgenommen
from mitarbeiter;
-- select * from v_urlaub;

-- Punkt 2 (Eine View mit zwei Tabellen erstellen bzw mit join)
create view v_praemie
as
select mitarbeiter.name,
	   mitarbeiter.vorname,
       sachpraemie.praemie,
       sachpraemie.grund
from mitarbeiter
inner join sachpraemie on mitarbeiter.mitarbeiterid = sachpraemie.mitarbeiterid;
-- select * from v_praemie;

-- Punkt 3 (Eine View mit zwei Tabellen und Sortierung erstellen bzw mit join und order by)
create view v_mitarbeiterbonus
as
select name, vorname, bonuszahlung as bonus
from mitarbeiter
inner join bonus on mitarbeiter.mitarbeiterid = bonus.mitarbeiterid
order by bonus;
-- select * from v_mitarbeiterbonus;

-- Punkt 4 (Eine Zeile in der View nachträglich einfügen)
create view v_mitarbeiterkrankenkasse
as
select name, vorname, krankenversicherung
from mitarbeiter;
describe mitarbeiter;
-- mitarbeiterid ist nicht auto_increment, deshalb können wir die Zeile nicht dierekt in die View einfügen
insert into mitarbeiter (mitarbeiterid, name, vorname, krankenversicherung)
values (51, 'Muster', 'Musterman', 'Muster Krankenkasse');
-- select *from v_mitarbeiterkrankenkasse;

-- Punkt 5 (Eine View entfernen)
drop view v_mitarbeiterkrankenkasse;