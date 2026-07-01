CREATE TABLE clientes (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome_completo VARCHAR(255) NOT NULL,
    documento VARCHAR(20) UNIQUE NOT NULL,
    tipo_cliente VARCHAR(10) NOT NULL,
    data_nascimento DATE,
    email VARCHAR(254),
    telefone VARCHAR(50)
);