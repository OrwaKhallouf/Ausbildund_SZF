-- Punkt 1 ( Eine Tabelle erstellen mit Kompination primärschlüssel und Daten einfügen )
-- Tabelle erstellen
create table produktionmaschinen(
	maschine_ID int not null,
    variante int not null,
    bezeichnung varchar(200),
    primary key (maschine_ID, variante)
    );
-- Daten einfügen
insert into produktionmaschinen
	values (1, 1, "Schweißroboter Typ A Konfig 1"),
		   (1, 2, "Schweißroboter Typ A Konfig 2");
-- Punkt 2 ( Eine Tabelle erstellen mit normal primärschlüssel und Daten einfügen)
-- Tabelle löschen
drop table produktionmaschinen;
-- Tabelle erstellen
create table produktionmaschinen(
	global_ID int primary key,
	maschine_ID int not null,
    variante int not null,
    bezeichnung varchar(200),
    unique (maschine_ID, variante)
    );
-- Daten einfügen
insert into produktionmaschinen
	values (1, 101, 1, "Schweißroboter Typ A Konfig 1"),
		   (2, 101, 2, "Schweißroboter Typ A Konfig 2"),
           (3, 102, 1, "Bohrmaschine Typ B Konfig 1"),
           (4, 102, 2, "Bohrmaschine Typ B Konfig 2");
-- Punkt 3
-- Tabelle löschen
drop table produktionmaschinen;
-- Tabelle erstelln
create table produktionmaschinen(
	global_ID int primary key,
    laufzeit int not null, -- not null setzen, damit die bedienung ohne Fehlern funktioniert
    maxlaufzeit int not null,
	maschine_ID int not null,
    variante int not null,
    bezeichnung varchar(200),
    unique (maschine_ID, variante)
    );
-- Bedienung, um laufzeit und maxlaufzeit zu vergleichen
alter table produktionmaschinen
	add constraint check_laufzeit
		check ( laufzeit < maxlaufzeit);
-- werte in der Tabelle einfügen
insert into produktionmaschinen
	values (1, 200, 100000, 101, 1, "Schweißroboter Typ A Konfig 1"),
		   (2, 300, 100000, 101, 2, "Schweißroboter Typ A Konfig 2");