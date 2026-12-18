package com.pedidos.processing_service.modelo;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "pedidos")
public record Pedido(

        @Id
        String id,

        String cliente,
        String produto,
        Integer quantidade,

        @Field(targetType = FieldType.DECIMAL128)
        BigDecimal valorUnitario,

        @Field(targetType = FieldType.DECIMAL128)
        BigDecimal valorTotal,

        StatusPedido status,
        LocalDateTime dataCriacao

) {
}
