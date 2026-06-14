package sicredi.desafio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sicredi.desafio.dto.CreditoRequest;
import sicredi.desafio.dto.CreditoResponse;
import sicredi.desafio.integracao.ProdutoCreditoClient;
import sicredi.desafio.repository.CreditoRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class CreditoService {

    private final ProdutoCreditoClient produtoCreditoClient;
    private final CreditoRepository creditoRepository;

    @Autowired
    public CreditoService(ProdutoCreditoClient produtoCreditoClient, CreditoRepository creditoRepository) {
        this.produtoCreditoClient = produtoCreditoClient;
        this.creditoRepository = creditoRepository;
    }

    @Transactional
    public String contratarCredito(CreditoRequest request) {
        validarRegrasAgro(request);

        boolean isPermitido = produtoCreditoClient.permiteContratacao(
                request.getCodigoProdutoCredito(),
                request.getSegmento(),
                request.getValorOperacao()
        );

        if (!isPermitido) {
            throw new IllegalArgumentException("Produto não permite contratação com as condições informadas.");
        }

        return creditoRepository.salvarOperacao(request, LocalDateTime.now());
    }

    public CreditoResponse consultarOperacao(String idOperacaoCredito) {
        return creditoRepository.buscarOperacaoPorId(idOperacaoCredito);
    }

    private void validarRegrasAgro(CreditoRequest request) {
        if ("AGRO".equalsIgnoreCase(request.getSegmento())) {
            if (request.getAreaBeneficiadaHa() == null ||
                    request.getAreaBeneficiadaHa().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Operações AGRO exigem área beneficiada maior que zero.");
            }
        }
    }
}