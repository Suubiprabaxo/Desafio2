package sicredi.desafio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditoRequest {
    private Long idAssociado;
    private BigDecimal valorOperacao;
    private String segmento;
    private String codigoProdutoCredito;
    private String codigoConta;
    private BigDecimal areaBeneficiadaHa;


}
