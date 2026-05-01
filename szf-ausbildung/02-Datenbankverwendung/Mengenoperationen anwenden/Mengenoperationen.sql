-- Punkt 1 (Daten aus zwei Tabellen ohne Duplikate aufrufen )
select name, vorname from niederlassungbelgien
union
select name, vorname from niederlassungholland;
-- Punkt 2 ( Daten aus zwei Tabellen mit Duplikaten aufrufen )
select name, vorname from niederlassungbelgien
union all
select name, vorname from niederlassungholland;
-- Punkt 3 ( Daten aus drei Tabellen ohne Duplikate aufrufen )
select name, vorname from niederlassungbelgien
union
select name, vorname from niederlassungholland
union
select name, vorname from niederlassungschweiz;
-- Punkt 4 ( Schnittmenge Daten aus zwei Tabellen ohne Duplikate aufrufen )
select name, vorname from niederlassungbelgien
intersect
select name, vorname from niederlassungholland;
-- Punkt 5 ( Differenz Daten aus zwei Tabellen ohne Duplikate aufrufen )
select name, vorname from niederlassungholland
except
select name, vorname from niederlassungbelgien;
-- Punkt 6 ( Daten aus zwei Tabellen ohne Duplikate aufrufen, wo status aktiv ist)
select name, vorname, status from niederlassungbelgien
where status = "aktiv"
union
select name, vorname, status from niederlassungholland
where status = "aktiv";
-- Punkt 6 ( Daten aus zwei Tabellen ohne Duplikate aufrufen, bei name geordnet)
select name, vorname from niederlassungbelgien
union
select name, vorname from niederlassungholland
order by name;