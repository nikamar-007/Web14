CREATE TABLE IF NOT EXISTS lab1_results (
    id SERIAL PRIMARY KEY,
    source_text VARCHAR(255) NOT NULL,
    delimiter VARCHAR(50) NOT NULL,
    result_text VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    login VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS tickets (
    id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(id),
    title VARCHAR(255) NOT NULL,
    description TEXT,
    status VARCHAR(50) NOT NULL
);
