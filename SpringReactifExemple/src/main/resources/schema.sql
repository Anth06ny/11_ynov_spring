-- Création de la table Movie si elle n'existe pas
CREATE TABLE IF NOT EXISTS movie (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     title VARCHAR(255),
    length INT
    );
