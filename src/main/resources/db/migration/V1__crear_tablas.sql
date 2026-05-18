CREATE TABLE comuna
(
    id          INTEGER NOT NULL,
    nombre      VARCHAR2(255),
    distrito_id INTEGER,
    CONSTRAINT pk_comuna PRIMARY KEY (id)
);

CREATE TABLE distrito
(
    id        INTEGER NOT NULL,
    region_id INTEGER,
    CONSTRAINT pk_distrito PRIMARY KEY (id)
);

CREATE TABLE region
(
    id     INTEGER NOT NULL,
    nombre VARCHAR2(255),
    numero VARCHAR2(255),
    CONSTRAINT pk_region PRIMARY KEY (id)
);

ALTER TABLE comuna
    ADD CONSTRAINT FK_COMUNA_ON_DISTRITO FOREIGN KEY (distrito_id) REFERENCES distrito (id);

ALTER TABLE distrito
    ADD CONSTRAINT FK_DISTRITO_ON_REGION FOREIGN KEY (region_id) REFERENCES region (id);