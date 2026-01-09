-- ============================================
-- Sample Data for Player Evaluation Database
-- Run this after running database.sql
-- ============================================

USE player_evaluation;

-- Sample Players (matching the exam paper data)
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

-- Sample Player Indices (matching the exam paper data)
INSERT INTO player_index (player_id, index_id, value) VALUES 
(1, 1, 90),  -- Id: 1, Cristiano Ronaldo - speed: 90
(2, 2, 90),  -- Id: 2, Cristiano Ronaldo - strength: 90
(3, 3, 1),   -- Id: 3, Cristiano Ronaldo - accurate: 1
(4, 1, 90),  -- Id: 4, Messi - speed: 90
(5, 2, 90),  -- Id: 5, Messi - strength: 90
(6, 3, 1),   -- Id: 6, Messi - accurate: 1
(7, 1, 90),  -- Id: 7, Rooney - speed: 90
(8, 2, 90),  -- Id: 8, Rooney - strength: 90
(9, 3, 1),   -- Id: 9, Rooney - accurate: 1
(10, 3, 1);  -- Id: 10, Beckham - accurate: 1
