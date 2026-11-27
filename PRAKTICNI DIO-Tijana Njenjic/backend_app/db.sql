CREATE TABLE vlasnik (
    id SERIAL PRIMARY KEY,
    ime VARCHAR(50) NOT NULL,
    prezime VARCHAR(50) NOT NULL,
    telefon VARCHAR(50)
);

CREATE TABLE veterinar (
    id SERIAL PRIMARY KEY,
    ime VARCHAR(50) NOT NULL,
    prezime VARCHAR(50) NOT NULL,
    specijalizacija VARCHAR(100)
);

CREATE TABLE ljubimac (
    id SERIAL PRIMARY KEY,
    ime VARCHAR(50) NOT NULL,
    vrsta VARCHAR(50) NOT NULL,
    rasa VARCHAR(100),
    datum_rodjenja DATE,
    vlasnik_id INT NOT NULL,
    CONSTRAINT fk_ljubimac_vlasnik
        FOREIGN KEY (vlasnik_id) REFERENCES vlasnik(id)
);

CREATE TABLE pregled (
    id SERIAL PRIMARY KEY,
    datum DATE NOT NULL,
    opis TEXT,
    ljubimac_id INT NOT NULL,
    veterinar_id INT NOT NULL,
    CONSTRAINT fk_pregled_ljubimac
        FOREIGN KEY (ljubimac_id) REFERENCES ljubimac(id),
    CONSTRAINT fk_pregled_veterinar
        FOREIGN KEY (veterinar_id) REFERENCES veterinar(id)
);

CREATE TABLE terapija (
    id SERIAL PRIMARY KEY,
    naziv VARCHAR(100) NOT NULL,
    doza VARCHAR(100),
    trajanje VARCHAR(100),
    opis TEXT,
    pregled_id INT NOT NULL,
    CONSTRAINT fk_terapija_pregled
        FOREIGN KEY (pregled_id) REFERENCES pregled(id)
);


INSERT INTO vlasnik (ime, prezime, telefon) VALUES
('Marko', 'Markovic', '065111222'),
('Jovana', 'Jovanovic', '066222333'),
('Mile', 'Milic', '065333444');

INSERT INTO veterinar (ime, prezime, specijalizacija) VALUES
('Milana', 'Milanic', 'Interna medicina'),
('Gojko', 'Gojkovic', 'Hirurgija');

INSERT INTO ljubimac (ime, vrsta, rasa, datum_rodjenja, vlasnik_id) VALUES
('Zepa', 'Pas', 'Haski', '2021-05-12', 1),
('Ljubisa', 'Macka', '', '2024-08-20', 2),
('Simo', 'Pas', 'Labrador', '2020-03-15', 3),
('Pero', 'Macka', 'Evropska kratkodlaka', '2023-01-10', 1);

INSERT INTO pregled (datum, opis, ljubimac_id, veterinar_id) VALUES
('2026-09-15', 'Redovan sistematski pregled', 1, 1),
('2026-09-18', 'Pregled zbog povracanja i gubitka apetita', 2, 1),
('2026-09-20', 'Povreda prednje sape', 3, 2),
('2026-09-22', 'Kastracija', 1, 2);

INSERT INTO terapija (naziv, doza, trajanje, opis, pregled_id) VALUES
('Vitamin B kompleks', '1 tableta dnevno', '10 dana', 'Dodatak ishrani', 1),
('Probiotik', '1 kapsula dnevno', '7 dana', 'Podrska probavi', 2),
('Antiupalna terapija', '1 tableta dnevno', '5 dana', 'Smanjenje upale i bola', 3),
('Analgetik', '1 tableta dnevno', '3 dana', 'Terapija poslije zahvata', 4);