create database sport_verein;
create table trainer(
		trainer_id int auto_increment primary key,
        name varchar(50) not null,
        gehalt decimal (10,2)
);
create table ausbildungen(
		ausbildung_id int auto_increment primary key,
        bezeichnung varchar(100) not null
);
create table teams(
		team_id int auto_increment primary key,
        name varchar(50) not null,
        trainer_id int,
        foreign key(trainer_id) references trainer(trainer_id)
);
create table spieler(
		spieler_id int auto_increment primary key,
        name varchar(50) not null,
        team_id int,
        foreign key(team_id) references teams(team_id)
);
create table trainer_ausbildung(
		trainer_id int,
        ausbildung_id int,
        primary key(trainer_id,ausbildung_id),
        foreign key(trainer_id) references trainer(trainer_id),
        foreign key(ausbildung_id) references ausbildungen(ausbildung_id)
);
insert into trainer (name, gehalt) values
('Max Mustermann', 3500.00),
('Julia Schmitz', 4200.50),
('Thomas Becker', 3900.75),
('Sandra Meier', 4600.00),
('Klaus Huber', 3100.25),
('Laura Klein', 3850.00),
('Peter König', 4300.00),
('Anna Braun', 3700.00);
insert into ausbildungen (bezeichnung) values
('UEFA B-Lizenz'),
('UEFA A-Lizenz'),
('UEFA Pro-Lizenz'),
('Sportwissenschaft Studium'),
('Fitnesstrainer A-Lizenz'),
('Psychologie für Trainer'),
('Kinder- und Jugendtraining'),
('Datenanalyse im Fußball');
insert into trainer_ausbildung (trainer_id, ausbildung_id) values
(1, 1), (1, 4),
(2, 1), (2, 2), (2, 6),
(3, 2), (3, 5),
(4, 1), (4, 7),
(5, 1), (5, 8),
(6, 3), (6, 4),
(7, 1), (7, 5), (7, 6),
(8, 2), (8, 7), (8, 8);
insert into teams (name, trainer_id) values
('FC Blitz', 1),
('TSV Sturm', 2),
('SV Welle', 3),
('SC Rakete', 4),
('VfB Tempo', 5),
('ASV Technik', 6),
('FC Vision', 7),
('Union Taktik', 8);
insert into spieler (name, team_id) values
('Lukas Meyer', 1), ('Jonas Weber', 1), ('Stefan Arnold', 1),
('Elena Schröder', 2), ('Tobias Schulz', 2), ('Sarah Winkler', 2),
('Nina Berger', 3), ('Kai Zimmermann', 3), ('Lea Sommer', 3),
('Marc Richter', 4), ('Julia Engel', 4), ('Robin Stahl', 4),
('Sebastian Wolf', 5), ('Tim Hoffmann', 5), ('Emma Herzog', 5),
('David Kirsch', 6), ('Laura Albrecht', 6), ('Finn Busch', 6),
('Leon Hartmann', 7), ('Amelie Köhler', 7), ('Noah Paulsen', 7),
('Mia Bergmann', 8), ('Julian König', 8), ('Sophie Lenz', 8);

-- Liste alle Spieler*innen mit Teams, sortiert nach name
create table team_spieler as
select spieler.name as spieler, teams.name as team
from spieler
join teams on spieler.team_id = teams.team_id
order by spieler.name asc;

-- Liste der Trainer*innen , gruppiert und sortiert nach Ausbildung
create table trainer_group as
select ausbildungen.bezeichnung, group_concat(trainer.name)
from trainer
join trainer_ausbildung on trainer.trainer_id = trainer_ausbildung.trainer_id
join ausbildungen on trainer_ausbildung.ausbildung_id = ausbildungen.ausbildung_id
group by ausbildungen.bezeichnung order by ausbildungen.bezeichnung asc;

-- Liste alle spieler*innen mit den zugehörigen Trainer*innen
create table spieler_trainer as
select spieler.name as spieler, trainer.name as trainer
from spieler
join teams on spieler.team_id = teams.team_id
join trainer on teams.trainer_id = trainer.trainer_id;

-- gehalt alle trainer*innen um 25 % erhöhen
update trainer
set gehalt = gehalt * 1.25;
create table trainer_lohnerhöheung as
select * from trainer;
