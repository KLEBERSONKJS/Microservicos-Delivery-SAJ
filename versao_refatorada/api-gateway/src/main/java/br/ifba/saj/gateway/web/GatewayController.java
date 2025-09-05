package br.ifba.saj.gateway.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class GatewayController {

    private final RestTemplate http = new RestTemplate();

    @Value("${routes.pedido}")
    String pedidoRoute;
    @Value("${routes.usuario}")
    String usuarioRoute;
    @Value("${routes.pagamento}")
    String pagamentoRoute;

    @GetMapping("/pedidos/novo")
    public ResponseEntity<String> novoForm() {
        // Proxy simples do HTML do pedido (demonstração)
        return http.getForEntity(pedidoRoute + "/pedidos/novo", String.class);
    }

    @PostMapping("/pedidos")
    public ResponseEntity<String> criarPedido(@RequestParam Long usuarioId, @RequestParam double valor) {
        return http.postForEntity(pedidoRoute + "/pedidos?usuarioId=" + usuarioId + "&valor=" + valor, null, String.class);
    }
}
