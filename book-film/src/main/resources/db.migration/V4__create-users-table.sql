CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE users (
                       id UUID DEFAULT gen_random_uuid() PRIMARY KEY UNIQUE NOT NULL,
                       userName VARCHAR(100) NOT NULL,
                       email VARCHAR(100) NOT NULL UNIQUE,
                       password VARCHAR(100) NOT NULL,
                       dataNasc TIMESTAMP NOT NULL,
                       role VARCHAR(100) NOT NULL
);