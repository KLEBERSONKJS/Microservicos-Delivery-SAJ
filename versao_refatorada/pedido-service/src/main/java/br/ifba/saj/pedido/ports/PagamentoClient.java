package br.ifba.saj.pedido.ports;

public interface PagamentoClient {
    boolean cobrar(double valor);

    String pagar(Long usuarioId, double valor);
}
