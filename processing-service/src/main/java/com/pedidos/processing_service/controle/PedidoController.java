package com.pedidos.processing_service.controle;


import com.pedidos.processing_service.dto.AtualizarStatusRequest;
import com.pedidos.processing_service.modelo.Pedido;
import com.pedidos.processing_service.servico.GerenciamentoPedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class PedidoController {

    private final GerenciamentoPedidoService pedidoService;

    public PedidoController(GerenciamentoPedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarPedidos();
    }

    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable String id) {
        return pedidoService.buscarPorId(id);
    }

    @PatchMapping("/{id}/status")
    public Pedido atualizarStatus(
            @PathVariable String id,
            @RequestBody AtualizarStatusRequest request
    ) {
        return pedidoService.atualizarStatus(id, request.status());
    }
}
