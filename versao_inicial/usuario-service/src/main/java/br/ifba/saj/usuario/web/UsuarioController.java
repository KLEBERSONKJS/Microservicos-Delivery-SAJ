package br.ifba.saj.usuario.web;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final Map<Long, String> fakeDb = new HashMap<>();

    public UsuarioController() {
        fakeDb.put(1L, "Pila");
        fakeDb.put(2L, "Maria");
    }

    @GetMapping("/{id}")
    public Map<String,Object> get(@PathVariable Long id) {
        Map<String,Object> resp = new LinkedHashMap<>();
        resp.put("id", id);
        resp.put("nome", fakeDb.getOrDefault(id, "Desconhecido"));
        return resp;
    }
}
