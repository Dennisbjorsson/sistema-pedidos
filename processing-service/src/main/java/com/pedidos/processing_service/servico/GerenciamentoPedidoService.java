package com.pedidos.processing_service.servico;

import com.pedidos.processing_service.excecao.PedidoNaoEncontradoException;
import com.pedidos.processing_service.modelo.Pedido;
import com.pedidos.processing_service.modelo.StatusPedido;
import com.pedidos.processing_service.repositorio.PedidoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GerenciamentoPedidoService {

    private final PedidoRepository pedidoRepository;

    public GerenciamentoPedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(String id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNaoEncontradoException(id));
    }

    public Pedido atualizarStatus(String id, StatusPedido status) {

        if (status == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O status do pedido é obrigatório"
            );
        }

        Pedido pedido = buscarPorId(id);

        Pedido pedidoAtualizado = new Pedido(
                pedido.id(),
                pedido.cliente(),
                pedido.produto(),
                pedido.quantidade(),
                pedido.valorUnitario(),
                pedido.valorTotal(),
                status,
                pedido.dataCriacao()
        );

        return pedidoRepository.save(pedidoAtualizado);
    }
}
