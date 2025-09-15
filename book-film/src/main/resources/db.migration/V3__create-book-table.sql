CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE book(
                      id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
                      name VARCHAR(100) NOT NULL,
                      genre VARCHAR(100) NOT NULL,
                      statusType VARCHAR(100) NOT NULL,
                      score INTEGER,
                      description VARCHAR(100),
                      author VARCHAR(250) NOT NULL,
                      inicial_month TIMESTAMP,
                      end_month TIMESTAMP,
                      publisher VARCHAR(30) NOT NULL,
                      usuario_id UUID,
                      FOREIGN KEY (usuario_id) REFERENCES users(id)
);