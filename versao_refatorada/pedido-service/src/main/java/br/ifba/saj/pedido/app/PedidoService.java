package br.ifba.saj.pedido.app;

import br.ifba.saj.pedido.core.Pedido;
import br.ifba.saj.pedido.ports.PagamentoClient;
import br.ifba.saj.pedido.ports.UsuarioClient;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final UsuarioClient usuarioClient;
    private final PagamentoClient pagamentoClient;

    public PedidoService(UsuarioClient usuarioClient, PagamentoClient pagamentoClient) {
        this.usuarioClient = usuarioClient;
        this.pagamentoClient = pagamentoClient;
    }

    public Pedido criar(Long usuarioId, double valor) {
        String nome = usuarioClient.obterNome(usuarioId);
        boolean pago = pagamentoClient.cobrar(valor);
        String msg = pago ? "Pagamento aprovado." : "Pagamento em fallback/recusado.";
        return new Pedido(usuarioId, valor, pago, "Pedido para " + nome + ": " + msg);
    }
}
