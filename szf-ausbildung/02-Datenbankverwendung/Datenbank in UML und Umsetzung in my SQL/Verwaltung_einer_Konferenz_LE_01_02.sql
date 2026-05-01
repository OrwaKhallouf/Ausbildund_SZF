-- Eine Tabbele für Teilnehmer*innen erstellen
create table participant(
	id_participant int auto_increment primary key,
	name varchar(100) not null,
    email varchar(100) not null,
    organisation varchar(100) not null
    );
-- Eine Tabbele für Referent*innen erstellen
create table speaker(
	id_speaker int auto_increment primary key,
	name varchar(100) not null,
    email varchar(100) not null,
    organisation varchar(100) not null
    );
-- Eine Tabbele für Themen erstellen
create table theme(
	id_theme int auto_increment primary key,
	theme varchar(100) not null,
    description text not null,
    id_speaker int,-- Referent*innen Tabelle verknüpfen 
    foreign key (id_speaker) references speaker(id_speaker)
    );
create table Participant_theme(
    id_theme int,	-- Referent*innen und Themen Tabellen verknüpfen
    id_participant int,
    foreign key (id_theme) references theme(id_theme),
    foreign key (id_participant) references participant(id_participant)
    );
/*insert into participant (name,email,organisation)
values 
("Erste Muster","erste@gmail.com","AAAA"),
("Zweite Muster","zweite@gmail.com","BBBB");
insert into speaker (name,email,organisation)
values 
("Erste Speaker","speaker1@gmail.com","CCCC"),
("Zweite Speaker","speaker2@gmail.com","DDDD");
insert into theme (theme,description,id_speaker)
values 
("Erste Thema","wie kann man etwas machen 1","1"),
("Zweite Thema","wie kann man etwas machen 2","2");
insert into Participant_theme (id_participant,id_theme)
values 
("1","1"),
("2","1");
select * from Participant_theme; */