package br.ifba.saj.pedido.adapters;

import br.ifba.saj.pedido.ports.UsuarioClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class UsuarioHttpClient implements UsuarioClient {

    private final RestTemplate http = new RestTemplate();

    @Value("${usuario.service.url}")
    String usuarioUrl;

    @Override
    public String obterNome(Long id) {
        Map resp = http.getForObject(usuarioUrl + "/usuarios/" + id, Map.class);
        return (String) resp.getOrDefault("nome", "Desconhecido");
    }

    @Override
    public String buscarNome(Long usuarioId) {
        return "";
    }
}
