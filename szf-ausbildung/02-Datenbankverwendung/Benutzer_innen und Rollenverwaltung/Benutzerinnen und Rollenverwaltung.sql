-- Punkt 1 ( Neue Benutzer mit schreiben, lesen und ändern Rechte einfügen )
create user if not exists orwa@localhost
identified by "secret";
grant select, insert, update on uebungsdatenbank.artikel
to orwa;
select * from artikel;
-- Punkt 2 ( Benutzersrechte und Benutzer entfernen )
revoke all privileges,
	grant option from orwa;
drop user orwa;
-- Punkt 3 ( Benutzer*innenrolle anlegen )
create role if not exists 'vertrieb'@'localhost';
grant select, insert, update
    on uebungsdatenbank.artikel to 'vertrieb'@'localhost';
create user if not exists 'franz'@'localhost'
    identified by '12345';
create user if not exists 'maria'@'localhost'
    identified by '54321';
grant 'vertrieb' to 'franz'@'localhost';
grant 'vertrieb' to 'maria'@'localhost';
select * from artikel;
revoke insert, update on uebungsdatenbank.artikel from 'vertrieb';
drop role 'vertrieb'@'localhost';