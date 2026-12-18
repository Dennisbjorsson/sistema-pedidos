package com.pedidos.processing_service.consumidor;

import com.pedidos.processing_service.dto.PedidoEvento;
import com.pedidos.processing_service.servico.PedidoService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoConsumer {

    private final PedidoService pedidoService;

    public PedidoConsumer(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @KafkaListener(topics = "${app.kafka.topico}")
    public void consumir(PedidoEvento evento) {

        System.out.println(
                "Pedido recebido: " + evento.id()
        );

        pedidoService.processar(evento);
    }
}
