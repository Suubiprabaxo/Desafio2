package sicredi.desafio.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import sicredi.desafio.dto.CreditoRequest;
import sicredi.desafio.dto.CreditoResponse;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Properties;
import java.util.UUID;

@Repository
public class CreditoRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final Properties sqlQueries;

    @Autowired
    public CreditoRepository(NamedParameterJdbcTemplate jdbcTemplate,
                             @Qualifier("sqlQueries") Properties sqlQueries) {
        this.jdbcTemplate = jdbcTemplate;
        this.sqlQueries = sqlQueries;
    }

    public String salvarOperacao(CreditoRequest request, LocalDateTime dataContratacao) {
        String idOperacao = UUID.randomUUID().toString();

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("idOperacao", idOperacao)
                .addValue("idAssociado", request.getIdAssociado())
                .addValue("valorOperacao", request.getValorOperacao())
                .addValue("segmento", request.getSegmento())
                .addValue("codigoProduto", request.getCodigoProdutoCredito())
                .addValue("codigoConta", request.getCodigoConta())
                .addValue("areaBeneficiada", request.getAreaBeneficiadaHa())
                .addValue("dataContratacao", dataContratacao);

        jdbcTemplate.update(sqlQueries.getProperty("insert.operacao"), params);

        if ("PJ".equalsIgnoreCase(request.getSegmento())) {
            salvarVinculoPj(idOperacao, request.getIdAssociado());
        }

        return idOperacao;
    }

    private void salvarVinculoPj(String idOperacao, Long idAssociado) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("idOperacao", idOperacao)
                .addValue("idAssociado", idAssociado);

        jdbcTemplate.update(sqlQueries.getProperty("insert.vinculo.pj"), params);
    }

    public CreditoResponse buscarOperacaoPorId(String idOperacao) {
        MapSqlParameterSource params = new MapSqlParameterSource("idOperacao", idOperacao);

        try {
            return jdbcTemplate.queryForObject(
                    sqlQueries.getProperty("select.operacao"),
                    params,
                    (rs, rowNum) -> mapRowToResponse(rs)
            );
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            throw new IllegalArgumentException("Operação de crédito não encontrada.");
        }
    }

    private CreditoResponse mapRowToResponse(ResultSet rs) throws SQLException {
        CreditoRequest request = new CreditoRequest();
        request.setIdAssociado(rs.getLong("id_associado"));
        request.setValorOperacao(rs.getBigDecimal("valor_operacao"));
        request.setSegmento(rs.getString("segmento"));
        request.setCodigoProdutoCredito(rs.getString("codigo_produto"));
        request.setCodigoConta(rs.getString("codigo_conta"));
        request.setAreaBeneficiadaHa(rs.getBigDecimal("area_beneficiada"));

        CreditoResponse response = new CreditoResponse();
        response.setIdOperacaoCredito(rs.getString("id_operacao"));
        response.setDados(request);
        response.setDataContratacao(rs.getTimestamp("data_contratacao").toLocalDateTime());

        return response;
    }
}
