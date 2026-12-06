-- Dump da Agenda Telefônica (MySQL 8)
-- Para importar:  mysql -u root -p < agenda_telefonica.sql

DROP DATABASE IF EXISTS agenda_telefonica;
CREATE DATABASE agenda_telefonica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE agenda_telefonica;

CREATE TABLE contato (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL UNIQUE,
    telefone VARCHAR(20)  NOT NULL,
    email    VARCHAR(100)
) ENGINE=InnoDB;

INSERT INTO contato (nome, telefone, email) VALUES
('Ana Souza',        '(61) 99876-5432', 'ana.souza@email.com'),
('Bruno Lima',       '(62) 99123-4567', 'bruno.lima@email.com'),
('Carla Mendes',     '(61) 98456-7890', 'carla.mendes@email.com'),
('Diego Ferreira',   '(64) 99234-5678', 'diego.ferreira@email.com'),
('Eduarda Costa',    '(62) 98765-4321', 'eduarda.costa@email.com'),
('Felipe Rocha',     '(61) 99345-6789', 'felipe.rocha@email.com'),
('Gabriela Alves',   '(62) 99456-1234', 'gabriela.alves@email.com'),
('Henrique Martins', '(61) 98123-9876', 'henrique.martins@email.com');
