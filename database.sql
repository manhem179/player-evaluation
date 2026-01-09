-- ============================================
-- Player Evaluation Database Schema
-- Web Component Development using Java - Exam Paper
-- ============================================

-- Create Database
CREATE DATABASE IF NOT EXISTS player_evaluation;
USE player_evaluation;

-- ============================================
-- Table: indexer
-- ============================================
CREATE TABLE IF NOT EXISTS indexer (
    index_id INT(11) NOT NULL AUTO_INCREMENT,
    name VARCHAR(64) NOT NULL,
    valueMin FLOAT NOT NULL,
    valueMax FLOAT NOT NULL,
    PRIMARY KEY (index_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ============================================
-- Table: player
-- ============================================
CREATE TABLE IF NOT EXISTS player (
    player_id INT(11) NOT NULL AUTO_INCREMENT,
    name VARCHAR(64) NOT NULL,
    full_name VARCHAR(128) NOT NULL,
    age VARCHAR(10) NOT NULL,
    index_id INT(11) NOT NULL,
    PRIMARY KEY (player_id),
    FOREIGN KEY (index_id) REFERENCES indexer(index_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ============================================
-- Table: player_index
-- ============================================
CREATE TABLE IF NOT EXISTS player_index (
    id INT(11) NOT NULL AUTO_INCREMENT,
    player_id INT(11) NOT NULL,
    index_id INT(11) NOT NULL,
    value FLOAT NOT NULL,
    PRIMARY KEY (id),
    FOREIGN KEY (player_id) REFERENCES player(player_id),
    FOREIGN KEY (index_id) REFERENCES indexer(index_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- ============================================
-- Insert Initial Data: indexer
-- ============================================
INSERT INTO indexer (name, valueMin, valueMax) VALUES ('speed', 10, 100);
INSERT INTO indexer (name, valueMin, valueMax) VALUES ('strength', 0, 10);
INSERT INTO indexer (name, valueMin, valueMax) VALUES ('accurate', 0, 1);

-- ============================================
-- Sample Data (Optional - for testing)
-- ============================================
-- Uncomment below to insert sample player data

/*
-- Sample Players
INSERT INTO player (name, full_name, age, index_id) VALUES 
('Cristiano Ronaldo', 'Cristiano Ronaldo', '20', 1),
('Cristiano Ronaldo', 'Cristiano Ronaldo', '20', 2),
('Cristiano Ronaldo', 'Cristiano Ronaldo', '20', 3),
('Messi', 'Lionel Messi', '18', 1),
('Messi', 'Lionel Messi', '18', 2),
('Messi', 'Lionel Messi', '18', 3),
('Rooney', 'Wayne Rooney', '20', 1),
('Rooney', 'Wayne Rooney', '20', 2),
('Rooney', 'Wayne Rooney', '20', 3),
('Beckham', 'David Beckham', '20', 3);

-- Sample Player Indices
INSERT INTO player_index (player_id, index_id, value) VALUES 
(1, 1, 90),  -- Cristiano Ronaldo - speed: 90
(2, 2, 90),  -- Cristiano Ronaldo - strength: 90
(3, 3, 1),   -- Cristiano Ronaldo - accurate: 1
(4, 1, 90),  -- Messi - speed: 90
(5, 2, 90),  -- Messi - strength: 90
(6, 3, 1),   -- Messi - accurate: 1
(7, 1, 90),  -- Rooney - speed: 90
(8, 2, 90),  -- Rooney - strength: 90
(9, 3, 1),   -- Rooney - accurate: 1
(10, 3, 1);  -- Beckham - accurate: 1
*/

-- ============================================
-- End of Script
-- ============================================
