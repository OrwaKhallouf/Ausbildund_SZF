DELETE FROM titel
WHERE musikrichtung_id IN (
SELECT musikrichtung_id FROM musikrichtung
WHERE m_richtung = 'Pop');
CREATE TABLE musikrichtung_delete AS
SELECT * FROM titel;