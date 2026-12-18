package com.pedidos.processing_service.repositorio;



import com.pedidos.processing_service.modelo.Pedido;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PedidoRepository
        extends MongoRepository<Pedido, String> {
}