create database Owlter;

use Owlter; 

CREATE TABLE tb_usuarios (
    id_usuario INT PRIMARY KEY AUTO_INCREMENT,
    nm_usuario VARCHAR(100) NOT NULL,
    nr_telefone VARCHAR(20),
    ds_senha VARCHAR(255) NOT NULL,
    dt_nascimento DATE,
    ds_email VARCHAR(100) UNIQUE NOT NULL,
    ds_foto_perfil VARCHAR(255)
);

CREATE TABLE tb_categorias (
    id_categoria INT PRIMARY KEY AUTO_INCREMENT,
    nm_categoria VARCHAR(100) NOT NULL,
    ds_descricao_padrao TEXT
);

CREATE TABLE tb_abrigos (
    id_abrigo INT PRIMARY KEY AUTO_INCREMENT,
    nm_abrigo VARCHAR(100) NOT NULL,
    ds_descricao TEXT,
    ds_contato VARCHAR(100),
    vl_longitude DECIMAL(10,7) NOT NULL,
    vl_latitude DECIMAL(10,7) NOT NULL
);

CREATE TABLE tb_alertas (
    id_alerta INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    id_categoria INT NOT NULL,
    vl_latitude DECIMAL(10,7) NOT NULL,
    vl_longitude DECIMAL(10,7) NOT NULL,
    ds_severidade TINYINT CHECK (ds_severidade BETWEEN 1 AND 5),
    ds_descricao TEXT,

    FOREIGN KEY (id_usuario) REFERENCES tb_usuarios(id_usuario),
    FOREIGN KEY (id_categoria) REFERENCES tb_categorias(id_categoria)
);

CREATE TABLE tb_feedbacks (
    id_feedback INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    id_alerta INT,
    id_abrigo INT,
    ds_comentario TEXT,
    ds_midia VARCHAR(255),
    nr_rating TINYINT CHECK (nr_rating BETWEEN 1 AND 5),

    FOREIGN KEY (id_usuario) REFERENCES tb_usuarios(id_usuario),
    FOREIGN KEY (id_alerta) REFERENCES tb_alertas(id_alerta),
    FOREIGN KEY (id_abrigo) REFERENCES tb_abrigos(id_abrigo)
);

CREATE TABLE tb_votos (
    id_voto INT PRIMARY KEY AUTO_INCREMENT,
    id_usuario INT NOT NULL,
    id_feedback INT NOT NULL,
    vl_voto ENUM('confirmar', 'negar') NOT NULL,

    FOREIGN KEY (id_usuario) REFERENCES tb_usuarios(id_usuario),
    FOREIGN KEY (id_feedback) REFERENCES tb_feedbacks(id_feedback)
);

-- Insert 

INSERT INTO tb_usuarios (nm_usuario, nr_telefone, ds_senha, dt_nascimento, ds_email, ds_foto_perfil) VALUES
('João Silva', '11999999999', 'senha_hash_joao', '1992-04-12', 'joao.silva@email.com', 'joao.jpg'),
('Maria Souza', '11988888888', 'senha_hash_maria', '1988-07-23', 'maria.souza@email.com', 'maria.png');

INSERT INTO tb_categorias (nm_categoria, ds_descricao_padrao) VALUES
('Enchente', 'Alagamentos em vias públicas.'),
('Deslizamento', 'Deslizamento de terra em áreas de risco.');

INSERT INTO tb_abrigos (nm_abrigo, ds_descricao, ds_contato, vl_longitude, vl_latitude) VALUES
('Abrigo Municipal', 'Abrigo com capacidade para 300 pessoas.', '(11) 1234-5678', -46.633308, -23.550520),
('Escola Refúgio', 'Estrutura escolar adaptada como abrigo.', '(11) 9876-5432', -46.634085, -23.589616);

INSERT INTO tb_alertas (id_usuario, id_categoria, vl_latitude, vl_longitude, ds_severidade, ds_descricao) VALUES
(1, 1, -23.556789, -46.635432, 4, 'Rua completamente alagada.'),
(2, 2, -23.558888, -46.637777, 3, 'Deslizamento parcial próximo ao morro.');

INSERT INTO tb_feedbacks (id_usuario, id_alerta, id_abrigo, ds_comentario, ds_midia, nr_rating) VALUES
(1, 1, NULL, 'Situação complicada, cuidado!', 'alerta1.jpg', 5),
(2, NULL, 1, 'Abrigo limpo e bem organizado.', 'abrigo1.jpg', 4);

INSERT INTO tb_votos (id_usuario, id_feedback, vl_voto) VALUES
(1, 1, 'confirmar'),
(2, 2, 'negar');

-- Update 

UPDATE tb_usuarios
SET nr_telefone = '11977777777'
WHERE id_usuario = 1;


UPDATE tb_categorias
SET ds_descricao_padrao = 'Deslizamentos causados por chuvas intensas.'
WHERE id_categoria = 2;

UPDATE tb_abrigos
SET ds_descricao = 'Capacidade para 350 pessoas.'
WHERE id_abrigo = 1;

UPDATE tb_alertas
SET ds_severidade = 5,
    ds_descricao = 'Situação crítica: evacuação imediata.'
WHERE id_alerta = 1;

UPDATE tb_feedbacks
SET ds_comentario = 'Situação sob controle.',
    nr_rating = 4
WHERE id_feedback = 1;

UPDATE tb_votos
SET vl_voto = 'confirmar'
WHERE id_voto = 2;

-- Delete

DELETE FROM tb_feedbacks
WHERE id_feedback = 2;


DELETE FROM tb_votos
WHERE id_voto = 2;


DELETE FROM tb_alertas
WHERE id_alerta = 2;


DELETE FROM tb_abrigos
WHERE id_abrigo = 2;


DELETE FROM tb_usuarios
WHERE id_usuario = 2;

select * from tb_usuarios; 