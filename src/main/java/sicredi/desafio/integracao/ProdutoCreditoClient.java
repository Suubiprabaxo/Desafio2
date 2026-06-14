package sicredi.desafio.integracao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import sicredi.desafio.dto.PermissaoContratacaoResponse;

import java.math.BigDecimal;

@Component
public class ProdutoCreditoClient {

    private final RestTemplate restTemplate;
    private static final String API_URL = "https://desafio-credito-sicredi.wiremockapi.cloud/produtos-credito/{codigo}/permite-contratacao";

    @Autowired
    public ProdutoCreditoClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Retryable(
            value = { RestClientException.class },
            maxAttempts = 3,
            backoff = @Backoff(delay = 2000, multiplier = 1.5)
    )
    public boolean permiteContratacao(String codigo, String segmento, BigDecimal valor) {
        String url = UriComponentsBuilder.fromHttpUrl(API_URL)
                .queryParam("segmento", segmento)
                .queryParam("valorFinanciado", valor)
                .buildAndExpand(codigo)
                .toUriString();

        PermissaoContratacaoResponse response = restTemplate.getForObject(url, PermissaoContratacaoResponse.class);
        return response != null && response.isPermiteContratar();
    }
}
