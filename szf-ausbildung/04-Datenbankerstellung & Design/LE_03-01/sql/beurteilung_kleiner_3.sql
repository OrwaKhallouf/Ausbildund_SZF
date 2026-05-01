CREATE TABLE beurteilung_kleiner_3 AS
SELECT 
  titel.titel_id,
  titel.name AS titel_name,
  titel.beurteilung,
  titel.cd_id,
  cd.cd_titel
FROM titel
JOIN cd ON titel.cd_id = cd.cd_id
WHERE cd.cd_titel = 'Greatest Hits' AND titel.beurteilung < 3;