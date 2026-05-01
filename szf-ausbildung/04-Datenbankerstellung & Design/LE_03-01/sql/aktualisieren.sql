UPDATE musikrichtung
SET m_richtung = CASE
    WHEN m_richtung = 'Schlager' THEN 'deutsche Schlager'
    WHEN m_richtung = 'Classic' THEN 'Klassik'
    ELSE m_richtung
END;