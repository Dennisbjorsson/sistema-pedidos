package com.pedidos.order_service.modelo;


import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Pedido(
        String id,
        String cliente,
        String produto,
        Integer quantidade,
        BigDecimal valorUnitario,
        BigDecimal valorTotal,
        StatusPedido status,
        LocalDateTime dataCriacao
) {
}
