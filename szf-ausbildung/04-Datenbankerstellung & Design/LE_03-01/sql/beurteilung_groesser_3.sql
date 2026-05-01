CREATE TABLE beurteilung_groesser_3 AS
SELECT * FROM titel WHERE beurteilung >= 3
ORDER BY beurteilung DESC, name ASC;