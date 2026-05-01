CREATE TABLE auswertung AS
SELECT musikrichtung.m_richtung AS musikrichtung,
	   COUNT(*) AS anzahl_titel
FROM titel
JOIN musikrichtung ON titel.musikrichtung_id = musikrichtung.musikrichtung_id
GROUP BY musikrichtung.m_richtung
ORDER BY anzahl_titel DESC;