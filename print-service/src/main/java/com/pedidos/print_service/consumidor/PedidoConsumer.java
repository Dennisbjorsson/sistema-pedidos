package com.pedidos.print_service.consumidor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoConsumer {

    private static final Logger logger =
            LoggerFactory.getLogger(PedidoConsumer.class);

    @KafkaListener(topics = "${app.kafka.topico}")
    public void consumirPedido(String mensagem) {

        logger.info("Novo pedido recebido pelo print-service");

        logger.info("Dados do pedido: {}", mensagem);

    }
}