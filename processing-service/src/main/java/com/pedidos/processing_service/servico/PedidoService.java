package com.pedidos.processing_service.servico;

import com.pedidos.processing_service.dto.PedidoEvento;
import com.pedidos.processing_service.modelo.Pedido;
import com.pedidos.processing_service.modelo.StatusPedido;
import com.pedidos.processing_service.repositorio.PedidoRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public void processar(PedidoEvento evento) {

        Pedido pedido = new Pedido(
                evento.id(),
                evento.cliente(),
                evento.produto(),
                evento.quantidade(),
                evento.valorUnitario(),
                evento.valorTotal(),
                StatusPedido.PROCESSADO,
                evento.dataCriacao()
        );

        try {
            pedidoRepository.insert(pedido);

            System.out.println(
                    "Pedido salvo no MongoDB: " + pedido.id()
            );

        } catch (DuplicateKeyException e) {

            System.out.println(
                    "Pedido já processado: " + pedido.id()
            );
        }
    }
}