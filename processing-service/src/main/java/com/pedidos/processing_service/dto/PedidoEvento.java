package com.pedidos.processing_service.dto;

import com.pedidos.processing_service.modelo.StatusPedido;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoEvento(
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
