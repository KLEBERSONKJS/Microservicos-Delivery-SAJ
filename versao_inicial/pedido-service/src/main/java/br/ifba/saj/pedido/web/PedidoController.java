package br.ifba.saj.pedido.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Controller
public class PedidoController {

    private final RestTemplate http = new RestTemplate();

    @Value("${usuario.service.url}")
    String usuarioUrl;

    @Value("${pagamento.service.url}")
    String pagamentoUrl;

    @GetMapping("/pedidos/novo")
    public String form(Model model) {
        return "novo-pedido";
    }

    @PostMapping("/pedidos")
    public String criar(@RequestParam Long usuarioId, @RequestParam double valor, Model model) {
        // God Service: busca usuário diretamente
        ResponseEntity<Map> usuario = http.getForEntity(usuarioUrl + "/usuarios/" + usuarioId, Map.class);
        String nome = (String) usuario.getBody().get("nome");

        // God Service: cobra diretamente
        ResponseEntity<Map> resp = http.postForEntity(pagamentoUrl + "/pagamentos/cobrar?valor=" + valor, null, Map.class);
        boolean aprovado = (Boolean) resp.getBody().get("aprovado");

        String msg = aprovado
                ? "Pedido criado para " + nome + " com pagamento APROVADO."
                : "Pedido criado para " + nome + " mas pagamento RECUSADO.";
        model.addAttribute("mensagem", msg);
        return "novo-pedido";
    }
}
