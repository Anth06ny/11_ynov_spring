-- MERGE ... KEY(title) : insère le film seulement s'il n'existe pas déjà
-- (sinon les films seraient réinsérés à chaque démarrage)
MERGE INTO movie (title, length) KEY (title) VALUES
    ('Inception', 148),
    ('The Matrix', 136),
    ('Interstellar', 169),
    ('Parasite', 132),
    ('The Godfather', 175);