package com.pedidos.order_service.excecao;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class TratamentoExcecoes {

    @ExceptionHandler(PedidoInvalidoException.class)
    public ResponseEntity<Map<String, String>> pedidoInvalido(
            PedidoInvalidoException e
    ) {
        return ResponseEntity
                .badRequest()
                .body(Map.of("erro", e.getMessage()));
    }

    @ExceptionHandler(FalhaKafkaException.class)
    public ResponseEntity<Map<String, String>> falhaKafka(
            FalhaKafkaException e
    ) {
        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of("erro", e.getMessage()));
    }
}