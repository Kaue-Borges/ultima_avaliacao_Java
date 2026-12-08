
CREATE DATABASE IF NOT EXISTS campeonato_robos;
USE campeonato_robos;

CREATE TABLE IF NOT EXISTS robo (
    codigo INT NOT NULL PRIMARY KEY,
    ordem_cadastro BIGINT NOT NULL AUTO_INCREMENT UNIQUE,
    nome VARCHAR(100) NOT NULL,
    ataque INT NOT NULL,
    defesa INT NOT NULL,
    energia INT NOT NULL DEFAULT 100,
    vitorias INT NOT NULL DEFAULT 0,
    derrotas INT NOT NULL DEFAULT 0,
    empates INT NOT NULL DEFAULT 0,
    pontos INT NOT NULL DEFAULT 0,
    tipo VARCHAR(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
    CHECK (codigo > 0),
    CHECK (CHAR_LENGTH(TRIM(nome)) > 0),
    CHECK (ataque BETWEEN 10 AND 30),
    CHECK (defesa BETWEEN 0 AND 20),
    CHECK (energia BETWEEN 0 AND 100),
    CHECK (vitorias >= 0),
    CHECK (derrotas >= 0),
    CHECK (empates >= 0),
    CHECK (pontos >= 0),
    CHECK (CAST(vitorias AS SIGNED) + CAST(derrotas AS SIGNED)
           + CAST(empates AS SIGNED) <= 2147483647),
    CHECK (tipo IN ('Ofensivo', 'Defensivo', 'Equilibrado'))
) ;
