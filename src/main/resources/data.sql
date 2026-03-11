-- ───── SUPPRESSION DES TABLES ─────
DROP TABLE IF EXISTS characters;
DROP TABLE IF EXISTS campaign_users;
DROP TABLE IF EXISTS campaigns;
DROP TABLE IF EXISTS npcs;
DROP TABLE IF EXISTS monsters;
DROP TABLE IF EXISTS items;
DROP TABLE IF EXISTS spells;
DROP TABLE IF EXISTS rules;
DROP TABLE IF EXISTS game_systems;
DROP TABLE IF EXISTS users;

-- ───── UTILISATEURS ─────
-- Rôles disponibles :
--   USER       → joueur standard (par défaut)
--   GAME_MASTER → maître du jeu (peut être défini manuellement dans le profil)
--   ADMIN      → accès total à la gestion de l'application
CREATE TABLE users (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       first_name VARCHAR(250) NOT NULL,
                       last_name VARCHAR(250) NOT NULL,
                       pseudo VARCHAR(250) NOT NULL,
                       mail VARCHAR(250) UNIQUE NOT NULL,
                       password VARCHAR(60) NOT NULL,
                       role VARCHAR(50) DEFAULT 'USER' NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ───── SYSTÈMES DE JDR ─────
CREATE TABLE game_systems (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(250) NOT NULL,
                         description TEXT,
                         version VARCHAR(50)
);

-- ───── RÈGLES ─────
CREATE TABLE rules (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       system_id INT NOT NULL,
                       title VARCHAR(250) NOT NULL,
                       content TEXT,
                       category VARCHAR(250),
                       FOREIGN KEY (system_id) REFERENCES game_systems(id)
);

-- ───── SORTS ─────
CREATE TABLE spells (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        system_id INT NOT NULL,
                        name VARCHAR(250) NOT NULL,
                        description TEXT,
                        level VARCHAR(50),
                        school VARCHAR(250),
                        casting_time VARCHAR(250),
                        range VARCHAR(250),
                        duration VARCHAR(250),
                        FOREIGN KEY (system_id) REFERENCES game_systems(id)
);

-- ───── OBJETS ─────
CREATE TABLE items (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       system_id INT NOT NULL,
                       name VARCHAR(250) NOT NULL,
                       description TEXT,
                       type VARCHAR(250),
                       rarity VARCHAR(250),
                       FOREIGN KEY (system_id) REFERENCES game_systems(id)
);

-- ───── MONSTRES ─────
CREATE TABLE monsters (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          system_id INT NOT NULL,
                          name VARCHAR(250) NOT NULL,
                          description TEXT,
                          hit_points INT,
                          armor_class INT,
                          challenge_rating VARCHAR(50),
                          FOREIGN KEY (system_id) REFERENCES game_systems(id)
);

-- ───── PNJ ─────
CREATE TABLE npcs (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      system_id INT NOT NULL,
                      name VARCHAR(250) NOT NULL,
                      description TEXT,
                      role VARCHAR(250),
                      FOREIGN KEY (system_id) REFERENCES game_systems(id)
);

-- ───── CAMPAGNES ─────
CREATE TABLE campaigns (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           system_id INT NOT NULL,
                           owner_id INT NOT NULL,
                           name VARCHAR(250) NOT NULL,
                           description TEXT,
                           status VARCHAR(50) DEFAULT 'active',
                           created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                           FOREIGN KEY (system_id) REFERENCES game_systems(id),
                           FOREIGN KEY (owner_id) REFERENCES users(id)
);

-- ───── MEMBRES D'UNE CAMPAGNE ─────
CREATE TABLE campaign_users (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                campaign_id INT NOT NULL,
                                user_id INT NOT NULL,
                                role VARCHAR(50) DEFAULT 'player',
                                FOREIGN KEY (campaign_id) REFERENCES campaigns(id),
                                FOREIGN KEY (user_id) REFERENCES users(id)
);

-- ───── FICHES DE PERSONNAGE ─────
CREATE TABLE characters (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            campaign_id INT NOT NULL,
                            user_id INT NOT NULL,
                            system_id INT NOT NULL,
                            name VARCHAR(250) NOT NULL,
                            race VARCHAR(250),
                            class VARCHAR(250),
                            level INT DEFAULT 1,
                            stats JSON,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            FOREIGN KEY (campaign_id) REFERENCES campaigns(id),
                            FOREIGN KEY (user_id) REFERENCES users(id),
                            FOREIGN KEY (system_id) REFERENCES game_systems(id)
);

-- ───── DONNÉES DE TEST ─────
INSERT INTO users (first_name, last_name, pseudo, mail, password, role) VALUES
                                                                            ('Rénato', 'DURIEZ', 'Lyvandra', 'sakyo.fallen@gmail.com', '$2a$12$votreHashIci', 'ADMIN'),
                                                                            ('Jean', 'DUPONT', 'Thorin', 'jean.dupont@gmail.com', '$2a$12$votreHashIci', 'GAME_MASTER'),
                                                                            ('Marie', 'MARTIN', 'Elara', 'marie.martin@gmail.com', '$2a$12$votreHashIci', 'USER');

INSERT INTO game_systems (name, description, version) VALUES
    ('Donjons & Dragons', 'Le système de jeu de rôle le plus populaire au monde', '5e');

INSERT INTO rules (system_id, title, content, category) VALUES
    (1, 'Jet de sauvegarde', 'Un jet de sauvegarde représente une tentative de résister à un sort, un piège, un poison...', 'Combat');

INSERT INTO spells (system_id, name, description, level, school, casting_time, range, duration) VALUES
    (1, 'Boule de feu', 'Un éclair de flamme jaillit de votre doigt pointé vers un point que vous choisissez...', '3', 'Évocation', '1 action', '45 mètres', 'Instantanée');

INSERT INTO monsters (system_id, name, description, hit_points, armor_class, challenge_rating) VALUES
    (1, 'Gobelin', 'Petit humanoïde malveillant vivant dans des grottes sombres.', 7, 15, '1/4');