
package br.ifba.saj.pagamento.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FalhaController {

    @GetMapping("/pagamentos/simular-falha")
    public String simular(@RequestParam(defaultValue = "ok") String modo) {
        if ("timeout".equalsIgnoreCase(modo)) {
            try {
                Thread.sleep(8000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "demorado";
        }
        if ("erro".equalsIgnoreCase(modo)) {
            throw new RuntimeException("Falha proposital no pagamento");
        }
        return "ok";
    }
}
