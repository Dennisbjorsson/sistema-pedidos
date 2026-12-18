package com.pedidos.order_service.excecao;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
public class FalhaKafkaException extends RuntimeException {

    public FalhaKafkaException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}