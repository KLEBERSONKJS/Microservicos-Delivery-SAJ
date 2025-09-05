package br.ifba.saj.pedido.adapters;

import br.ifba.saj.pedido.ports.PagamentoClient;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
public class PagamentoHttpClient implements PagamentoClient {

    private final RestTemplate http = new RestTemplate();

    @Value("${pagamento.service.url}")
    String pagamentoUrl;

    @Override
    @CircuitBreaker(name = "pagamento", fallbackMethod = "cobrarFallback")
    @TimeLimiter(name = "pagamento")
    @Bulkhead(name = "pedidoCriacao", type = Bulkhead.Type.SEMAPHORE)
    public boolean cobrar(double valor) {
        Map resp = http.postForObject(pagamentoUrl + "/pagamentos/cobrar?valor=" + valor, null, Map.class);
        return (Boolean) resp.get("aprovado");
    }

    @Override
    public String pagar(Long usuarioId, double valor) {
        return "";
    }

    // Fallback (mesma assinatura + Throwable no final, conforme Resilience4j)
    public boolean cobrarFallback(double valor, Throwable t) {
        return false; // fallback: considera não aprovado, mas sem quebrar a cadeia
    }

}
