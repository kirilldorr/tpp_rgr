CREATE TABLE regions (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE oblasts (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    region_id INT REFERENCES regions(id) ON DELETE CASCADE
);

CREATE TABLE settlements (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    population INT,
    oblast_id INT REFERENCES oblasts(id) ON DELETE CASCADE
);

CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Passwords are base-64 encoded.
-- user -> dXNlcg==
-- admin -> YWRtaW4=
INSERT INTO users (username, password, role) VALUES ('user', 'dXNlcg==', 'ROLE_USER');
INSERT INTO users (username, password, role) VALUES ('admin', 'YWRtaW4=', 'ROLE_ADMIN');