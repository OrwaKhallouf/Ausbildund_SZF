-- Punkt 1 ( Weitere Qualifikation einfügen )
insert into qualifikationen
values (1, "SQL", "ITE","Informatik");
-- Punkt 2 ( Weitere Qualifikation einfügen)
insert into qualifikationen
values (2,"Sys-Admin", "ADA","Support");
-- Punkt 3 ( Nur Bezeichnung wert in Qualifikationen Tabelle einfügen )
insert into qualifikationen(qid, bezeichnung)
values (3, "Projektleitung");
-- Punkt 4 ( Daten in Zellen Auf Column Bezeichnung und Kuerzel ändern )
update qualglobal
set bezeichnung = "Second Level Helpdesk"
where qid = 2;
update qualglobal
set bezeichnung = "First Level Helpdesk", kuerzel = "FLH"
where qid = 3;
select bezeichnung, kuerzel from qualglobal;
-- Punkt 5 ( Werte in Column kuerzel Ändern)
update qualglobal
set kuerzel = "DBE"
where kuerzel = "DAT";
select kuerzel from qualglobal;
-- Punkt 6 (Eine Zeile von Tabelle löschen)
delete from qualglobalarchiv where qid = 2;
select * from qualglobalarchiv;
-- Punkt 7 (Mehrere Zeilen löschen)
delete from qualglobalarchiv where qid in (5,6,7);
select * from qualglobalarchiv;
-- Punkt 8 (Alle Zeilen in Tabelle löschen)
delete from qualglobalarchiv;
select * from qualglobalarchiv;