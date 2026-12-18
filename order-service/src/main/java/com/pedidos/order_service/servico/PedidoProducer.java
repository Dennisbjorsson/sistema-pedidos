package com.pedidos.order_service.servico;

import com.pedidos.order_service.excecao.FalhaKafkaException;
import com.pedidos.order_service.modelo.Pedido;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
public class PedidoProducer {

    private final KafkaTemplate<String, Pedido> kafkaTemplate;

    @Value("${app.kafka.topico}")
    private String topico;

    public PedidoProducer(KafkaTemplate<String, Pedido> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publicar(Pedido pedido) {

        try {
            kafkaTemplate.send(topico, pedido.id(), pedido)
                    .get(15, TimeUnit.SECONDS);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new FalhaKafkaException(
                    "Envio do pedido interrompido", e
            );

        } catch (ExecutionException | TimeoutException | RuntimeException e) {

            throw new FalhaKafkaException(
                    "Não foi possível confirmar o envio do pedido ao Kafka", e
            );
        }
    }
}
