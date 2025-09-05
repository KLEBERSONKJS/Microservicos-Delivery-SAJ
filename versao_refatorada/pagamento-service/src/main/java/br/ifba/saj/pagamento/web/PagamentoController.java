package br.ifba.saj.pagamento.web;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    @PostMapping("/cobrar")
    public Map<String,Object> cobrar(@RequestParam double valor) throws InterruptedException {
        // Simula eventual lentidão/falha
        if (ThreadLocalRandom.current().nextInt(5) == 0) {
            Thread.sleep(3000); // atraso
        }
        boolean aprovado = ThreadLocalRandom.current().nextBoolean();
        return Map.of("aprovado", aprovado, "valor", valor);
    }
}
