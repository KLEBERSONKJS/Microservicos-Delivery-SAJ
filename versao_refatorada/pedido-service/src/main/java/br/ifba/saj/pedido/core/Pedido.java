package br.ifba.saj.pedido.core;

public record Pedido(Long usuarioId, double valor, boolean pago, String mensagem) {}
