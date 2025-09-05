package br.ifba.saj.pedido.ports;

public interface UsuarioClient {
    String obterNome(Long id);

    String buscarNome(Long usuarioId);
}
