create database bankueberweisungen;
create table accounts(
    kontonummer int primary key,
    kontoinhaber varchar(100) not null,
    kontostand decimal(10,2)not null
);
insert into accounts
	values(1001,'Max Mustermann', 500.20),
		  (1002, 'Maria Musterfrau', 700.70),
          (1003, 'Martin Muster', 1500.50),
          (1004, 'Elga Maria', 300.40)
;
DELIMITER //
create procedure ueberweisung(
	in absender int,
    in empfaenger int,					-- Funktion mit Drei Parameter erstellen
    in betrag decimal(10,2)
)
begin
    declare absender_kontostand decimal(10,2);		-- Variable, um Kontostand zu speichern		
	-- Alle folgende Änderungen, wenn commit ausgeführt
    start transaction;								-- Absenderskontostand in Variable speichern				
    
    select kontostand into absender_kontostand
	from accounts where kontonummer = absender
	for update; -- Zeile speren, damit wärend überweisung niemand den kontostand ändert
	if absender_kontostand >= betrag and betrag > 0 then
		update accounts
        set kontostand = kontostand - betrag
		where kontonummer = absender;
		update accounts
        set kontostand = kontostand + betrag
		where kontonummer = empfaenger;
        commit;	-- Die Änderungen speichern, wenn alles geklappt 
	else
		rollback;-- Die Änderungen rückgängig machen, wenn es nicht geklappt 
	end if;
end//
DELIMITER ;
call ueberweisung(1001,1002,100.00);

select * from accounts;