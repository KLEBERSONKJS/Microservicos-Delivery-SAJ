
package br.ifba.saj.pedido.app;

import br.ifba.saj.pedido.core.Pedido;
import br.ifba.saj.pedido.ports.PagamentoClient;
import br.ifba.saj.pedido.ports.UsuarioClient;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class ResilientPedidoService {

    private final UsuarioClient usuarioClient;
    private final PagamentoClient pagamentoClient;

    public ResilientPedidoService(UsuarioClient usuarioClient, PagamentoClient pagamentoClient) {
        this.usuarioClient = usuarioClient;
        this.pagamentoClient = pagamentoClient;
    }
    @CircuitBreaker(name = "pagamento", fallbackMethod = "fallbackCriar")
    @Bulkhead(name = "pedidoBulkhead", type = Bulkhead.Type.SEMAPHORE)
    public Pedido criarResiliente(Long usuarioId, double valor) {
        String usuario = usuarioClient.obterNome(usuarioId); //
        boolean pago = pagamentoClient.cobrar(valor);        // retorna boolean já
        return new Pedido(usuarioId, valor, pago, "Pedido criado para " + usuario + (pago ? " [Pagamento OK]" : " [Pagamento recusado]"));
    }

    public Pedido fallbackCriar(Long usuarioId, double valor, Throwable ex) {
        return new Pedido(usuarioId, valor, false, "Pagamento indisponível no momento. Pedido pendente. Motivo: " + ex.getClass().getSimpleName());
    }

}
