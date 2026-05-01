-- Punkt 1 ( Mitarbeiter*innen eintritt und austritt Datum)
select   name, vorname, eintrittsdatum, austrittsdatum, austrittsgrund
from mitarbeiter;
-- Punkt 2 ( Die Abfrage in view Speichern)
create view austritt as
select   name, vorname, eintrittsdatum, austrittsdatum, austrittsgrund
from mitarbeiter;
-- Punkt 3 (Gesamte Mitarbeiter*innen Tabelle zeigen)
select * from mitarbeiter;
-- Punkt 4 ( Mitarbeiter*innen in Vertrieb Abteilung)
select name, vorname, abteilung
from mitarbeiter
where abteilung = "Vertrieb";
-- Punkt 5 ( Mitarbeiter*innen die, 30 Urlaubtage genommen haben)
select name, vorname, urlaubgenommen
from mitarbeiter
where urlaubgenommen = 30;
-- Punkt 6 ( Mitarbeiter*innen die, Kinder haben)
select name, vorname, anzahlkinder
from mitarbeiter
where anzahlkinder <> 0;
-- Punkt 7 ( Mitarbeiter*innen zwischen zwei datum eingestellt wurden)
select name, vorname, eintrittsdatum
from mitarbeiter
where eintrittsdatum between "1990-01-01" and "2000-01-01";
-- Punkt 8 ( Geschlechterspezifische Verteilung in Vertrieb abteilung prüfen )
select name, vorname, abteilung , geschlecht 
from mitarbeiter
where abteilung = "Vertrieb" and geschlecht = "w";
-- Punkt 9 ( Krankenkasse statistische Erhebung )
select name, vorname, krankenversicherung 
from mitarbeiter
where krankenversicherung = "MH Plus Bonn" or krankenversicherung = "IKK gesund plus";
-- Punkt 10 ( alleinerziehende Mütter Bonus)
select name, vorname, anzahlkinder 
from mitarbeiter
where geschlecht = "w" and verheiratet = "nein" and anzahlkinder <> 0;
-- Punkt 11 ( Krankenkasse Tabelle )
select * from krankenkasse
where krankenkassenid <= 10;
-- Punkt 12 ( Surtierkriterium Mitarbeiter Tabelle )
select name, vorname, abteilung
from mitarbeiter
order by abteilung , name , vorname;
-- Punkt 13 ( Aufsteigend sortieren)
select name, vorname, abteilung, bonus
from mitarbeiter
order by abteilung, bonus;
-- Punkt 14 ( Column umbenennen )
select name as Name, vorname as Vorname, strasse as Strasse,
hausnummer as Hausnummer, plz as Postleitzahl, ort as Ort
from mitarbeiter;
-- Punkt 15 (column ort Zähler)
select ort, count(mitarbeiterid) as Zähler
from mitarbeiter
group by ort;