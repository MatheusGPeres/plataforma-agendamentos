CREATE TABLE recurso (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    nome        VARCHAR(100) NOT NULL,
    descricao   VARCHAR(255),
    ativo       BOOLEAN      NOT NULL DEFAULT TRUE,
    criado_em   DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    CONSTRAINT pk_recurso PRIMARY KEY (id)
);

CREATE TABLE agendamento (
    id             BIGINT       NOT NULL AUTO_INCREMENT,
    recurso_id     BIGINT       NOT NULL,
    cliente_nome   VARCHAR(100) NOT NULL,
    cliente_email  VARCHAR(150) NOT NULL,
    inicio         DATETIME(6)  NOT NULL,
    fim            DATETIME(6)  NOT NULL,
    status         VARCHAR(20)  NOT NULL,
    criado_em      DATETIME(6)  NOT NULL DEFAULT CURRENT_TIMESTAMP(6),

    CONSTRAINT pk_agendamento PRIMARY KEY (id),
    CONSTRAINT fk_agendamento_recurso FOREIGN KEY (recurso_id) REFERENCES recurso (id),
    CONSTRAINT chk_agendamento_periodo CHECK (fim > inicio)
);

CREATE INDEX idx_agendamento_recurso_periodo ON agendamento (recurso_id, inicio, fim);