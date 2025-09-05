
package br.ifba.saj.pedido.web;

import br.ifba.saj.pedido.core.Pedido;
import br.ifba.saj.pedido.app.ResilientPedidoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/resiliente")
public class ResilientPedidoController {

    private final ResilientPedidoService service;

    public ResilientPedidoController(ResilientPedidoService service) {
        this.service = service;
    }

    @PostMapping("/pedidos")
    public Pedido criar(@RequestParam Long usuarioId, @RequestParam double valor) {
        return service.criarResiliente(usuarioId, valor);
    }
}
