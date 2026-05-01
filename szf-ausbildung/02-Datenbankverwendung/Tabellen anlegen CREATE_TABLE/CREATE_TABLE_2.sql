-- Punkt 1 ( Tabelle erstellen )
create table mageschenke(
	geschenk_ID smallint,
    artikel varchar(200) not null,
    preis decimal(5,2) not null,
    jahrzugehoerigkeit smallint not null,
    primary key (geschenk_ID)
    );
drop table mageschenke;
-- Punkt 2 ( Tabelle erstellen mit Beschrenkung (nicht gleiche Werte in Spalte))
create table mageschenke(
	geschenk_ID smallint,
    artikel varchar(200) not null,
    preis decimal(5,2) not null,
    jahrzugehoerigkeit smallint not null,
    primary key (geschenk_ID),
    unique (artikel)
    );
insert into mageschenke
    values (1,"Handy", 500.00, 20),
		   (2,"Armbanduhr", 350.00, 15);
insert into mageschenke 
	values (3,"Armbanduhr", 250.00, 10);
-- Fehlermeldung aussagt, dass ich den Wert "Armbanduhr" in Spalte artikel zweimal eingegeben habe
-- Punkt 3 (Standartwert für Spalte in erstellende Tabelle setzen )
alter table mageschenke
	alter preis set default 0.00;
-- Punkt 4 (Bedienung um, Werte in Spalte zu beschränken)
alter table mageschenke
	add constraint jahrzugehoerigkeit_check
		check ( jahrzugehoerigkeit in (5,10,15,20));
	 /* check (jahrzugehoerigkeit <> 0 and
			   jahrzugehoerigkeit %5 =0 and
               jahrzugehoerigkeit <21);*/
insert into mageschenke
    values (3,"Laptob", 500.00, 25);
-- Fehlermeldung aussagt, dass die Eingabe die einschränkungen von jahrzugehoerigkeit_check verstoßen hat 