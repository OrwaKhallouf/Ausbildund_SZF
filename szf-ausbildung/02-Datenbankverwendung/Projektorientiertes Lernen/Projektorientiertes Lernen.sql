-- Datenbank Erstaellen
create database shop_DB_khallouf;
-- Kunden Tabelle erstellen
create table kunden(
					kunden_id int primary key,
                    vorname varchar(50),
                    nachname varchar(50),
                    strasse varchar(50),
                    hausnummer varchar(10),
                    postleitzahl varchar(10),
                    stadt varchar(50),
                    telefonnummer varchar(20),
                    email varchar(50)
);
-- lieferanten Tabelle erstellen
create table lieferanten(
					     lieferanten_id int primary key,
						 name varchar(50),
						 strasse varchar(50),
						 hausnummer varchar(10),
						 postleitzahl varchar(10),
						 stadt varchar(50),
						 telefonnummer varchar(20),
						 email varchar(50)
);
-- artikel Tabelle erstellen
create table artikel(
					artikel_id int primary key,
                    bezeichnung varchar(100),
                    beschreibung text,
                    preis decimal(10,2),
                    lagerbestand int
);
-- verkauf Tabelle erstellen
create table verkauf(
					verkauf_id int primary key,
                    kunden_id int,
                    lieferanten_id int,
                    artikel_id int,
                    menge int,
                    datum date,
                    foreign key (kunden_id) references kunden(kunden_id),
                    foreign key (lieferanten_id) references lieferanten(lieferanten_id),
                    foreign key (artikel_id) references artikel(artikel_id)
);
-- Daten in den Kunden Tabelle einfügen
insert into kunden values
					(1,'Anna','Müller','kärtnerstraße','101','8053','Graz','0316 123123','annamueller@gmail.com'),
                    (2,'Mark','Fink','bahnhofstraße','200','1010','Wien','01 345345','mark@gmail.com'),
                    (3,'Josef','Schwarz','grazerstraße','50','8430','Leibnitz','03452 444555','josef@gmail.com')
;
-- Daten in den lieferanten Tabelle einfügen
insert into lieferanten values
							(1,'Muster Firma 1','Bahnhofgürtel','3','8020','Graz','0316 666555','post@gmail.com'),
                            (2,'Muster Firma 2','kasernstraße','33','8041','Graz','0316 777777','dhl@gmail.com'),
                            (3,'Muster Firma 3','Lendplaz','15','8020','Graz','0316 111222','dpd@gmail.com')
;
-- Daten in den artikel Tabelle einfügen
insert into artikel values
						(1,'Laptop','Leistungsstarker Business Labtop',1199.99,20),
                        (2,'Drucker','Farblaserdrucker mit WALAN',259.70,50),
                        (3,'Fernseher','4K Android Bildschirm',800.00,30),
                        (4,'Tastatur','Ergonomische Tastatur', 45.99,50)
;
-- Daten in den verkauf Tabelle einfügen
insert into verkauf values
						(1,1,1,1,2,'2025-05-19'),
                        (2,2,2,2,1,'2025-05-20'),
                        (3,1,2,4,2,'2025-05-21'),
                        (4,3,3,3,2,'2025-05-21')
;
-- Alle Kunden abfragen
select * from kunden;
-- Alle lieferanten abfragen
select * from lieferanten;
-- Alle artikel abfragen
select * from artikel;
-- Abfrage der Lagerbestands eines bestimmten Artikels
select bezeichnung, lagerbestand from artikel
where bezeichnung = 'Drucker';
-- Alle Verkäufe eines bestimmten Kunden abfragen
select kunden.vorname, kunden.nachname, artikel.bezeichnung, verkauf.menge
from ((verkauf
inner join kunden on verkauf.kunden_id = kunden.kunden_id)
inner join artikel on verkauf.artikel_id = artikel.artikel_id) 
where verkauf.kunden_id = 1;
-- Alle Verkäufe eines bestimmten lieferanten abfragen
select lieferanten.name, artikel.bezeichnung, verkauf.menge
from ((verkauf
inner join lieferanten on verkauf.lieferanten_id = lieferanten.lieferanten_id)
inner join artikel on verkauf.artikel_id = artikel.artikel_id) 
where verkauf.lieferanten_id = 2;
-- Abfrage alle Artikel, die unter einem bestimmten Pries liegen
select  bezeichnung, preis from artikel
where preis < 600;
-- Abfrage des Gesamtumsatzes des Shops
select sum(artikel.preis * verkauf.menge) as Gesamtumsatz
from verkauf
inner join artikel on verkauf.artikel_id = artikel.artikel_id;
-- Ändern der Lagerbestand eines Artikels um eine bestimmte Menge
update artikel
set lagerbestand = 18
where artikel_id = 1;
-- Löschen eine Kunden und aller zugehörigen Verkäufe
delete from verkauf where kunden_id =3;
delete from kunden where kunden_id =3;
-- -- Löschen eines Artikels und aller zugehörigen Verkäufe
delete from verkauf where artikel_id =4;
delete from artikel where artikel_id =4;
-- Alle Verkäufe mit den Informationen zu Kunden, Lieferanten und Artikel abfragen
select kunden.vorname,
	   kunden.nachname,
	   lieferanten.name,
       artikel.bezeichnung, 
       verkauf.menge
from (((verkauf
inner join kunden on verkauf.kunden_id = kunden.kunden_id)
inner join lieferanten on verkauf.lieferanten_id = lieferanten.lieferanten_id)
inner join artikel on verkauf.artikel_id = artikel.artikel_id);
-- Alle Artikel und Ihre Lieferanten abfragen
select artikel.bezeichnung, lieferanten.name
from ((verkauf
inner join artikel on verkauf.artikel_id = artikel.artikel_id)
inner join lieferanten on verkauf.lieferanten_id = lieferanten.lieferanten_id);
-- Eine View für alle Kunden und deren Umsätze
create view kunden_umsatz
as
select kunden.vorname,
	   kunden.nachname,
       sum(artikel.preis * verkauf.menge) as umsatz
from kunden
inner join verkauf on kunden.kunden_id = verkauf.kunden_id
inner join artikel on verkauf.artikel_id = artikel.artikel_id
group by nachname,vorname;
select * from kunden_umsatz;
-- Transaktion, um Lagerabstand eines Artikels zu reduzieren und einen Verkauf zu protokolieren
start transaction;
	update artikel
		set lagerbestand = lagerbestand - 4
		where artikel_id = 2;
	insert into verkauf
		values(3,2,3,2,4,current_date);
commit;
-- Transaktion , um neue Kunden und neuen Verkauf einzufügen

start transaction;
	insert into kunden
		values(3,'Josef','Schwarz','grazerstraße','50','8430','Leibnitz','03452 444555','josef@gmail.com');
	insert into verkauf
		values(4,1,2,3,5,current_date);
commit;
-- Transaktion, um Artikel preis zu ändern
start transaction;
	update artikel
	set preis = 50.00
	where artikel_id = 4;
commit;
-- Indizes
create index kunden_stadt
on kunden(stadt);

create index lieferanten_stadt
on lieferanten(stadt);

               
               
               

