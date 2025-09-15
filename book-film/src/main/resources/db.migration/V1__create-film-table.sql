CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE film(
                      id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
                      name VARCHAR(100) NOT NULL,
                      genre VARCHAR(100) NOT NULL,
                      statusType VARCHAR(100) NOT NULL,
                      score INTEGER,
                      description VARCHAR(100),
                      duration VARCHAR NOT NULL,
                      month TIMESTAMP,
                      usuario_id UUID,
                      FOREIGN KEY (usuario_id) REFERENCES users(id)
);