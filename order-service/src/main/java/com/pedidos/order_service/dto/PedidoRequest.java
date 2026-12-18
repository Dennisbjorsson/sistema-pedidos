package com.pedidos.order_service.dto;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PedidoRequest(

        @NotBlank(message = "O nome do cliente é obrigatório")
        String cliente,

        @NotBlank(message = "O nome do produto é obrigatório")
        String produto,

        @NotNull(message = "A quantidade é obrigatória")
        @Positive(message = "A quantidade deve ser maior que zero")
        Integer quantidade,

        @NotNull(message = "O valor unitário é obrigatório")
        @DecimalMin(value = "0.01",
                message = "O valor unitário deve ser maior que zero")
        BigDecimal valorUnitario

) {
}
