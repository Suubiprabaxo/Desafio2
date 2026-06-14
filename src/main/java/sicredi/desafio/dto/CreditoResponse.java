package sicredi.desafio.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditoResponse {
    private String idOperacaoCredito;
    private CreditoRequest dados;
    private LocalDateTime dataContratacao;
}
