CREATE TABLE gesamt AS
SELECT cd.cd_titel AS cd,
	   titel.name AS titel,
       interpreten.name AS intrpret,
       musikrichtung.m_richtung AS musikrichtung
FROM titel
JOIN cd ON titel.cd_id = cd.cd_id
JOIN interpreten ON titel.interpret_id = interpreten.interpret_id
JOIN musikrichtung ON titel.musikrichtung_id = musikrichtung.musikrichtung_id
ORDER BY cd.cd_titel ASC;