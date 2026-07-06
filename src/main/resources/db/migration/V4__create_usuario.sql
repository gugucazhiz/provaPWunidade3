CREATE TABLE usuario (
    id UUID PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    creation_date TIMESTAMP NOT NULL,
    modification_date TIMESTAMP NOT NULL
);

ALTER TABLE revinfo ADD COLUMN IF NOT EXISTS username VARCHAR(100);
