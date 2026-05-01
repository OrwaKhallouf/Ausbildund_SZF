-- Punkt 1 ( Tabelle umbenennen )
alter table artikel
rename to artikelaktuell;

-- Punkt 2 (Spalte umbenennen)
describe artikelaktuell;
alter table artikelaktuell
change column bezeichnung_artikel bezeichnung varchar(300) not null;

-- Punkt 3 (Spalte Datentyp ändern)
alter table artikelaktuell
modify status varchar(300);

-- Punkt 4 (PrimärSchlüssel nachträglich difinieren)
alter table artikelaktuell
add primary key (artikelid);

-- Punkt 5 (PrimärSchlüssel entfernen)
alter table artikelinfo
drop primary key;

-- Punkt 6 (Not Null Einschränkung einfügen)
alter table artikelaktuell
modify tiefe decimal(8,2) not null;

-- Punkt 7 (Not Null Einschränkung entfernen)
alter table artikelaktuell
modify tiefe decimal(8,2);

-- Punkt 8 (Standardwert setzen)
alter table artikelaktuell
modify preis decimal(8,2) not null default  0.00;

-- Punkt 9 (Standardwert entfernen)
alter table artikelaktuell
alter preis drop default;

-- Punkt 10 (Unique nachträglich einfügen)
alter table artikelaktuell
add constraint unique_bezeichnung unique (bezeichnung);
-- show index from artikelaktuell;
-- Punkt 11 (Check nachträglich einfügen)
 alter table artikelaktuell
add constraint check_preis check (preis < 1000);

-- Punkt 12 (check entfernen)
alter table artikelaktuell
drop check check_preis;

-- Punk 13 (Spalte nachträglich einfügen)
alter table artikelaktuell
add column kommentar varchar(300);

-- Punkt 14 (Spalte entfernen)
alter table artikelaktuell
drop column kommentar;


-- Punkt 15 (1:n Beziehung nachträglich einfügen)
alter table artikelinfo
add primary key (artikelid);
alter table positionartikel
add constraint fk_artikelinfo
foreign key (fk_artikelinfo_artikelid) references artikelinfo(artikelid);

-- Punkt 16 (1:n Beziehung entfernen)
alter table positionartikel
drop foreign key fk_artikelinfo;