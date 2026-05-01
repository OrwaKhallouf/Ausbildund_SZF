-- Punkt 1 (Mitarbeiter*innen Daten zeigen, die ein oder mehrere Sachprämie erhalten haben)
select name, vorname
	from mitarbeiter
    where mitarbeiterid in(
		select distinct mitarbeiterid
			from sachpraemie);

-- Punkt 2 (Die Summe der Preise, die jede Mitarbeiter*innen übergeben wurden)
select mitarbeiter.name, mitarbeiter.vorname, praemie.sum_preise
	from mitarbeiter
    -- Subquery Alias(praemie) mit der mitarbeiter-Tabelle verbinden – über den gemeinsamen Schlüssel mitarbeiterid.
    join ( -- Die Prämiesumme für jede Mitarbeiter*innen berechnen
		  select mitarbeiterid, sum(preis) as sum_preise
			from sachpraemie
            group by mitarbeiterid
		 ) 
         praemie on mitarbeiter.mitarbeiterid = praemie.mitarbeiterid;
-- Punkt 3 (Mitarbeiter*innen, denen Steuerklasse nicht in der Tabelle Steuerklasse hinterlegt ist )
       
select * from mitarbeiter
    where steuerklasse not in(
		select steuerklassezahl
			from steuerklasse);
            
-- Punkt 4 mit Exist (Mitarbeiter*innen, denen Steuerklasse nicht in der Tabelle Steuerklasse hinterlegt ist )
select * from mitarbeiter
    where mitarbeiter.steuerklasse is not null and not exists(
		select steuerklassezahl
			from steuerklasse 
            where steuerklasse.steuerklassezahl = mitarbeiter.steuerklasse);