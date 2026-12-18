package com.pedidos.order_service.controle;

import com.pedidos.order_service.dto.PedidoRequest;
import com.pedidos.order_service.modelo.Pedido;
import com.pedidos.order_service.servico.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public ResponseEntity<Pedido> cadastrar(
            @RequestBody PedidoRequest request
    ) {
        Pedido pedido = pedidoService.cadastrar(request);

        return ResponseEntity.accepted().body(pedido);
    }
}
