CREATE DATABASE IF NOT EXISTS gamevault
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE gamevault;

CREATE TABLE IF NOT EXISTS colecoes (
                                        id INT AUTO_INCREMENT PRIMARY KEY,
                                        nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(255),
    data_criacao DATE NOT NULL
    );

CREATE TABLE IF NOT EXISTS jogos (
                                     id INT AUTO_INCREMENT PRIMARY KEY,
                                     titulo VARCHAR(200) NOT NULL,
    genero VARCHAR(100) NOT NULL,
    plataforma VARCHAR(100) NOT NULL,
    nota DECIMAL(4,2) NOT NULL DEFAULT 0,
    horas_jogadas DECIMAL(10,2) NOT NULL DEFAULT 0,
    status VARCHAR(30) NOT NULL,
    colecao_id INT NOT NULL,

    CONSTRAINT fk_jogo_colecao
    FOREIGN KEY (colecao_id)
    REFERENCES colecoes(id)
    ON DELETE RESTRICT,

    CHECK (nota BETWEEN 0 AND 10),
    CHECK (horas_jogadas >= 0),
    CHECK (status IN (
           'JOGANDO',
           'ZERADO',
           'ABANDONADO',
           'DESEJADO'
                     ))
    );

SHOW TABLES;