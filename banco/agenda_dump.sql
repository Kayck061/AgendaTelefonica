-- Dump da Agenda Telefônica (MySQL)
DROP DATABASE IF EXISTS agenda_telefonica;
CREATE DATABASE agenda_telefonica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE agenda_telefonica;

CREATE TABLE contatos (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nome     VARCHAR(100) NOT NULL,
    telefone VARCHAR(20)  NOT NULL,
    email    VARCHAR(100)
) ENGINE=InnoDB;

INSERT INTO contatos (nome, telefone, email) VALUES
('Ana Paula Souza',     '(62) 99811-2233', 'ana.souza@email.com'),
('Bruno Carvalho',      '(62) 98765-4321', 'bruno.carvalho@email.com'),
('Carla Mendes',        '(61) 99123-4567', 'carla.mendes@email.com'),
('Diego Almeida',       '(62) 99999-1010', 'diego.almeida@email.com'),
('Eduarda Lima',        '(64) 98888-7766', 'eduarda.lima@email.com'),
('Fernando Rocha',      '(61) 99555-0001', 'fernando.rocha@email.com');
