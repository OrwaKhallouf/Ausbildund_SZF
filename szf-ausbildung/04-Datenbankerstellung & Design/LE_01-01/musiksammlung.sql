CREATE DATABASE musiksammlung;
CREATE TABLE cd(
	cd_id INT PRIMARY KEY,
    cd_titel VARCHAR(50)
);
CREATE TABLE interpreten(
	interpret_id INT PRIMARY KEY,
    name VARCHAR(50)
);
CREATE TABLE musikrichtung(
	musikrichtung_id INT PRIMARY KEY,
    m_richtung VARCHAR(50)
);
CREATE TABLE titel(
	titel_id INT PRIMARY KEY,
    name VARCHAR(50),
    beurteilung INT CHECK (beurteilung BETWEEN 1 AND 5),
    cd_id INT,
    interpret_id INT,
    musikrichtung_id INT,
    FOREIGN KEY (cd_id) REFERENCES cd(cd_id),
    FOREIGN KEY (interpret_id) REFERENCES interpreten(interpret_id),
    FOREIGN KEY (musikrichtung_id) REFERENCES musikrichtung(musikrichtung_id)
    );
    
