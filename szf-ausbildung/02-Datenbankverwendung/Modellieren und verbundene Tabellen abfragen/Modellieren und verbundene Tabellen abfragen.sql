create database bibliothekdatenbank;
-- Tabellen erstellen
create table verlag(
	verlagID int primary key,
    verlag varchar(200)
);
create table fachbereich(
	fachbereichsID int primary key,
    fachbereich varchar(200)
);
create table fachbuch(
	fachbuchID int primary key,
    ISBN varchar(20),
    titel varchar(200),
    verlagID int,
    foreign key (verlagID) references verlag(verlagID)
);
create table fachbereichfachbuch(
	fachbereichsID int,
	fachbuchID int,
    primary key (fachbereichsID, fachbuchID),
	foreign key (fachbereichsID) references fachbereich(fachbereichsID),
    foreign key (fachbuchID) references fachbuch(fachbuchID)
);
-- Daten einfügen
insert into verlag
	values (1, 'Programmier Verlag'),
		   (2, 'IT Technik Verlag'),
           (3, 'Elektrotechnik Verlag'),
           (4, 'Automatisierung Verlag'),
           (5, 'Medien Verlag')
;
insert into fachbereich
	values (1, 'Applikationsentwicklung'),
		   (2, 'IT Technik'),
           (3, 'Elektrotechnik'),
           (4, 'Automatisierungstechnik')
;
insert into fachbuch
	values (1,'1111', 'Applikationsentwicklung Fundamentals',1),
		   (2, '2222', 'Applikationsentwicklung Advanced',1),
           (3, '3333', 'IT Technik-Betriebstechnik Fundamentals',2),
           (4, '4444', 'IT Technik-Betriebstechnik Advanced',2),
           (5, '5555', 'IT Technik-Systemtechnik Fundamentals',2),
           (6, '6666', 'IT Technik-Systemtechnik Advanced',2),
           (7, '7777', 'Eletrotechnik l',3),
           (8, '8888', 'Eletrotechnik ll',3),
           (9, '9999', 'Robotik',4)
;
insert into fachbereichfachbuch
	values (1,1),
		   (1,2),
           (2,3),
           (2,4),
           (2,5),
           (2,6),
           (3,7),
           (3,8),
           (4,9)
;
-- Punkt 1 (Die Tabellen fachbuch und verlag zusammen verknüpfen über den Fremdschlüssel verlagID ) 
select fachbuch.titel, fachbuch.ISBN, fachbuch.verlagID, verlag.verlag, verlag.verlagID
	from fachbuch
	inner join verlag 
	on fachbuch.verlagID = verlag.verlagID;
-- Punkt 2
select fachbuch.titel, fachbuch.ISBN, fachbuch.verlagID, verlag.verlag, verlag.verlagID
	from fachbuch
	right join verlag 
	on fachbuch.verlagID = verlag.verlagID;
-- Punkt 3 (die Zeilen der Tabelle fachbuch mit den Zeilen der Tabelle verlag verbinden)
select fachbuch.titel, fachbuch.ISBN, fachbuch.verlagID, verlag.verlag, verlag.verlagID
	from fachbuch
	cross join verlag;
-- Punkt 4 ( Drei Tabellen verknüpfen)
select fachbuch.titel, fachbereich.fachbereich
	from fachbuch
inner join fachbereichfachbuch 
	on fachbuch.fachbuchID = fachbereichfachbuch.fachbuchID
inner join fachbereich 
	on fachbereichfachbuch.fachbereichsID = fachbereich.fachbereichsID;
-- Punkt 5 (Ausleihe Tabelle erstellen und Tabellenaliasse verwenden)
create table ausleihe (
	ausleiheID int,
	exemplarID int,
    von date,
    bis date,
    ISBN varchar(20),
    titel varchar(200),
    fachbuchID int,
    foreign key (fachbuchID) references fachbuch(fachbuchID),
    primary key (ausleiheID, exemplarID)
);
select fb.ISBN as fachbuch_isbn,
	   fb.titel as fachbuch_titel,
	   al.ISBN as ausleihe_isbn,
	   al.titel as ausleihe_titel,
	   al.von,
	   al.bis
	from fachbuch as fb
join ausleihe as al
	on fb.fachbuchID = al.fachbuchID;
