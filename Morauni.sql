CREATE SCHEMA Morauni;
USE Morauni;

CREATE TABLE usuarios (
	id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(50) NOT NULL,
    tipo ENUM('estudante', 'proprietario') NOT NULL,
    telefone VARCHAR(20),
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE imoveis (
	id INT PRIMARY KEY AUTO_INCREMENT,
    id_proprietario INT NOT NULL,
    titulo VARCHAR(100) NOT NULL,
    descricao TEXT,
    endereco VARCHAR(255) NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    estado VARCHAR(50) NOT NULL,
    preco_mensal DECIMAL(10,2),
    vagas_quarto INT,
    disponivel BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (id_proprietario) REFERENCES usuarios(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE locacoes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_imovel INT NOT NULL,
    id_usuario INT NOT NULL,
    data_inicio DATE NOT NULL,
    data_fim DATE,
    status ENUM('ativa', 'finalizada') DEFAULT 'ativa',
    FOREIGN KEY (id_imovel) REFERENCES imoveis(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE avaliacoes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    id_imovel INT NOT NULL,
    nota INT CHECK (nota BETWEEN 1 AND 5),
    comentario TEXT,
    data_avaliacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (id_imovel) REFERENCES imoveis(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

SELECT * FROM usuarios;

SELECT * FROM imoveis;

SELECT * FROM locacoes;

SELECT * FROM avaliacoes;