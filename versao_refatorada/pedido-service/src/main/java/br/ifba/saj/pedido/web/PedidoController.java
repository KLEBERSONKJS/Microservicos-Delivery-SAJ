package br.ifba.saj.pedido.web;

import br.ifba.saj.pedido.app.PedidoService;
import br.ifba.saj.pedido.core.Pedido;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping("/pedidos/novo")
    public String form() {
        return "novo-pedido";
    }

    @PostMapping("/pedidos")
    public String criar(@RequestParam Long usuarioId, @RequestParam double valor, Model model) {
        Pedido pedido = service.criar(usuarioId, valor);
        model.addAttribute("mensagem", pedido.mensagem());
        return "novo-pedido";
    }
}
