package sicredi.desafio;

import org.testng.annotations.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import sicredi.desafio.dto.CreditoRequest;
import sicredi.desafio.integracao.ProdutoCreditoClient;
import sicredi.desafio.repository.CreditoRepository;
import sicredi.desafio.service.CreditoService;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class CreditoServiceTest {

    @Mock
    private ProdutoCreditoClient produtoCreditoClient;

    @Mock
    private CreditoRepository creditoRepository;

    @InjectMocks
    private CreditoService creditoService;

    @Test
    public void devePermitirContratacaoSucesso() {
        CreditoRequest req = new CreditoRequest();
        req.setSegmento("PF");
        req.setCodigoProdutoCredito("101A");
        req.setValorOperacao(new BigDecimal("1000"));

        when(produtoCreditoClient.permiteContratacao("101A", "PF", new BigDecimal("1000"))).thenReturn(true);
        when(creditoRepository.salvarOperacao(any(), any())).thenReturn("ID-GERADO");

        String id = creditoService.contratarCredito(req);

        verify(creditoRepository, times(1)).salvarOperacao(any(), any());
    }
}