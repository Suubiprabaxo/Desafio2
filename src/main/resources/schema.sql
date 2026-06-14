CREATE TABLE operacao_credito (
                                  id_operacao VARCHAR(36) PRIMARY KEY,
                                  id_associado BIGINT NOT NULL,
                                  valor_operacao DECIMAL(19, 2) NOT NULL,
                                  segmento VARCHAR(10) NOT NULL,
                                  codigo_produto VARCHAR(10) NOT NULL,
                                  codigo_conta VARCHAR(20) NOT NULL,
                                  area_beneficiada DECIMAL(19, 2),
                                  data_contratacao TIMESTAMP NOT NULL
);

CREATE TABLE vinculo_socio_pj (
                                  id_operacao VARCHAR(36) NOT NULL,
                                  id_associado BIGINT NOT NULL,
                                  PRIMARY KEY (id_operacao, id_associado),
                                  FOREIGN KEY (id_operacao) REFERENCES operacao_credito(id_operacao)
);