CREATE TABLE IF NOT EXISTS game
(
    id           UUID PRIMARY KEY,
    title        VARCHAR(255) UNIQUE NOT NULL,
    played       BOOLEAN             NOT NULL,
    score        INT CHECK (score BETWEEN 0 AND 5),
    comment      VARCHAR(255),
    added_date   DATE                NOT NULL,
    updated_date TIMESTAMP
);

INSERT INTO game (id, title, played, score, comment, added_date, updated_date)
SELECT '123e4567-e89b-12d3-a456-426614174000', 'The Legend of Zelda: Breath of the Wild', true, 5, 'Best open world game.', '2024-01-10', '2024-02-01 20:30:00'
WHERE NOT EXISTS (SELECT 1 FROM game WHERE id = '123e4567-e89b-12d3-a456-426614174000');

INSERT INTO game (id, title, played, score, comment, added_date, updated_date)
SELECT '123e4567-e89b-12d3-a456-426614174001', 'Elden Ring', true, 4, 'Hard but fun.', '2024-03-05', '2024-04-12 22:15:00'
WHERE NOT EXISTS (SELECT 1 FROM game WHERE id = '123e4567-e89b-12d3-a456-426614174001');

INSERT INTO game (id, title, played, score, comment, added_date, updated_date)
SELECT '123e4567-e89b-12d3-a456-426614174002', 'Stardew Valley', true, 4, 'Relaxing farm game.', '2024-05-20', '2024-05-28 19:00:00'
WHERE NOT EXISTS (SELECT 1 FROM game WHERE id = '123e4567-e89b-12d3-a456-426614174002');

INSERT INTO game (id, title, played, score, comment, added_date, updated_date)
SELECT '123e4567-e89b-12d3-a456-426614174003', 'Baldur''s Gate 3', false, NULL, NULL, '2024-08-15', NULL
WHERE NOT EXISTS (SELECT 1 FROM game WHERE id = '123e4567-e89b-12d3-a456-426614174003');

INSERT INTO game (id, title, played, score, comment, added_date, updated_date)
SELECT '123e4567-e89b-12d3-a456-426614174004', 'Hollow Knight: Silksong', false, NULL, 'Waiting to play.', '2025-09-04', NULL
WHERE NOT EXISTS (SELECT 1 FROM game WHERE id = '123e4567-e89b-12d3-a456-426614174004');
