-- ============================================================
--  Flyway Migration Script
--  Version: V1
--  Description: Create tables and insert test data (H2)
--  Database: H2
-- ============================================================

-- ========================
-- TABLE: users
-- ========================
CREATE TABLE users (
    id_user UUID PRIMARY KEY ,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    old_password VARCHAR(255),
    permissoes VARCHAR(255) DEFAULT 'OPERADOR'
);

-- ========================
-- TABLE: dispositivos
-- ========================
CREATE TABLE dispositivos (
    id_dispositivo BIGINT AUTO_INCREMENT PRIMARY KEY,
    imei VARCHAR(50) NOT NULL UNIQUE,
    numero VARCHAR(20)
);

-- ========================
-- TABLE: colaboradores
-- ========================
CREATE TABLE colaboradores (
    id_colaborador BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    matricula VARCHAR(50),
    ativo BOOLEAN DEFAULT TRUE,
    cargo VARCHAR(100),
    id_dispositivo BIGINT NULL,
    CONSTRAINT fk_colaborador_dispositivo FOREIGN KEY (id_dispositivo)
        REFERENCES dispositivos (id_dispositivo)
        ON DELETE SET NULL
);

-- ========================
-- TABLE: coordenadas
-- ========================
CREATE TABLE coordenadas (
    id_coordenada UUID PRIMARY KEY,
    latitude DECIMAL(10,7) NOT NULL,
    longitude DECIMAL(10,7) NOT NULL,
    altitude DECIMAL(10,2),
    registrado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    id_dispositivo BIGINT NOT NULL,
    CONSTRAINT fk_coordenada_dispositivo FOREIGN KEY (id_dispositivo)
        REFERENCES dispositivos (id_dispositivo)
        ON DELETE CASCADE
);

-- ============================================================
-- INSERT DATA: USERS
-- ============================================================
INSERT INTO users (id_user, username, password, old_password, permissoes) VALUES
(RANDOM_UUID(), 'admin@trackerdevice.com', '123456', NULL, 'ADMIN'),
(RANDOM_UUID(), 'operador01', 'senha123', NULL, 'OPERADOR'),
(RANDOM_UUID(), 'operador02', 'senha321', NULL, 'OPERADOR'),
(RANDOM_UUID(), 'coord_maria', 'senha456', NULL, 'COORDENADOR'),
(RANDOM_UUID(), 'coord_pedro', 'senha654', NULL, 'COORDENADOR'),
(RANDOM_UUID(), 'dev_joao', 'senha789', NULL, 'DESENVOLVEDOR'),
(RANDOM_UUID(), 'dev_clara', 'senha987', NULL, 'DESENVOLVEDOR'),
(RANDOM_UUID(), 'gestor_jose', 'senha000', NULL, 'ADMIN');

-- ============================================================
-- INSERT DATA: DISPOSITIVOS
-- ============================================================
INSERT INTO dispositivos (imei, numero) VALUES
('123456789012345', '+5598999990001'),
('987654321098765', '+5598999990002'),
('555444333222111', '+5598999990003'),
('111222333444555', '+5598999990004'),
('999888777666555', '+5598999990005'),
('444333222111000', '+5598999990006'),
('112233445566778', '+5598999990007'),
('223344556677889', '+5598999990008'),
('334455667788990', '+5598999990009'),
('445566778899001', '+5598999990010');

-- ============================================================
-- INSERT DATA: COLABORADORES
-- ============================================================
INSERT INTO colaboradores (nome, cpf, matricula, ativo, cargo, id_dispositivo) VALUES
('Carlos Pereira', '123.456.789-00', 'MAT001', TRUE, 'Motorista', 1),
('Mariana Lopes', '987.654.321-00', 'MAT002', TRUE, 'Supervisora', 2),
('Roberto Dias', '111.222.333-44', 'MAT003', FALSE, 'Técnico', 3),
('Fernanda Souza', '222.333.444-55', 'MAT004', TRUE, 'Analista', 4),
('José Almeida', '333.444.555-66', 'MAT005', TRUE, 'Coordenador', 5),
('Beatriz Lima', '444.555.666-77', 'MAT006', TRUE, 'Auxiliar', 6),
('Ricardo Gomes', '555.666.777-88', 'MAT007', FALSE, 'Motorista', 7),
('Ana Paula', '666.777.888-99', 'MAT008', TRUE, 'Supervisora', 8),
('Tiago Silva', '777.888.999-00', 'MAT009', TRUE, 'Técnico', 9),
('Juliana Castro', '888.999.000-11', 'MAT010', TRUE, 'Coordenadora', 10);

-- ============================================================
-- INSERT DATA: COORDENADAS
-- ============================================================
-- Inserindo várias coordenadas por dispositivo
INSERT INTO coordenadas (id_coordenada, latitude, longitude, altitude, registrado_em, id_dispositivo) VALUES
(RANDOM_UUID(), -3.71839, -38.5433, 12.5, CURRENT_TIMESTAMP() - 600000, 1),
(RANDOM_UUID(), -3.71940, -38.5440, 13.2, CURRENT_TIMESTAMP() - 300000, 1),
(RANDOM_UUID(), -23.5505, -46.6333, 25.0, CURRENT_TIMESTAMP() - 180000, 2),
(RANDOM_UUID(), -22.9035, -43.2096, 18.7, CURRENT_TIMESTAMP(), 3),
(RANDOM_UUID(), -8.0476, -34.8770, 9.8, CURRENT_TIMESTAMP() - 240000, 4),
(RANDOM_UUID(), -15.7801, -47.9292, 11.0, CURRENT_TIMESTAMP() - 120000, 5),
(RANDOM_UUID(), -30.0346, -51.2177, 14.2, CURRENT_TIMESTAMP() - 60000, 6),
(RANDOM_UUID(), -12.9714, -38.5014, 8.6, CURRENT_TIMESTAMP() - 480000, 7),
(RANDOM_UUID(), -19.9167, -43.9345, 17.5, CURRENT_TIMESTAMP() - 360000, 8),
(RANDOM_UUID(), -1.4558, -48.4902, 6.9, CURRENT_TIMESTAMP() - 300000, 9),
(RANDOM_UUID(), -16.6869, -49.2648, 10.4, CURRENT_TIMESTAMP() - 120000, 10),
(RANDOM_UUID(), -22.315, -49.06, 15.8, CURRENT_TIMESTAMP(), 10);

-- ============================================================
-- END OF MIGRATION
-- ============================================================
