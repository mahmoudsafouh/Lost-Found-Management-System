-- Schema del database Lost & Found (SQLite).
-- Deriva dal diagramma E-R in docs/07_Persistenza_ER.md.
-- TODO: completare le tabelle con tipi, vincoli e chiavi esterne.

-- CREATE TABLE IF NOT EXISTS users (
--     id            TEXT PRIMARY KEY,
--     ...
-- );

-- CREATE TABLE IF NOT EXISTS reports (
--     id            TEXT PRIMARY KEY,
--     creator_id    TEXT NOT NULL REFERENCES users(id),
--     ...
-- );

-- CREATE TABLE IF NOT EXISTS claims (
--     id               TEXT PRIMARY KEY,
--     found_report_id  TEXT NOT NULL REFERENCES reports(id),
--     student_id       TEXT NOT NULL REFERENCES users(id),
--     ...
-- );

-- CREATE TABLE IF NOT EXISTS notifications (
--     id       TEXT PRIMARY KEY,
--     user_id  TEXT NOT NULL REFERENCES users(id),
--     ...
-- );
