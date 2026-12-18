package com.pedidos.processing_service.dto;

import com.pedidos.processing_service.modelo.StatusPedido;

public record AtualizarStatusRequest(
        StatusPedido status
) {
}