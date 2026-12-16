CREATE TABLE hotels
(
    id      BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name    VARCHAR(200) NOT NULL,
    country CHAR(2)      NOT NULL,
    region  VARCHAR(100),
    city    VARCHAR(100) NOT NULL,
    stars   SMALLINT     NOT NULL,
    CONSTRAINT chk_hotels_stars CHECK (stars BETWEEN 1 AND 5)
);
