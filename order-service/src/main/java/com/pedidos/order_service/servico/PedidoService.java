package com.pedidos.order_service.servico;

import com.pedidos.order_service.dto.PedidoRequest;
import com.pedidos.order_service.excecao.PedidoInvalidoException;
import com.pedidos.order_service.modelo.Pedido;
import com.pedidos.order_service.modelo.StatusPedido;
import jakarta.validation.Validator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoProducer pedidoProducer;
    private final Validator validator;

    public PedidoService(
            PedidoProducer pedidoProducer,
            Validator validator
    ) {
        this.pedidoProducer = pedidoProducer;
        this.validator = validator;
    }

    public Pedido cadastrar(PedidoRequest request) {

        validarPedido(request);

        BigDecimal valorTotal = request.valorUnitario()
                .multiply(BigDecimal.valueOf(request.quantidade()));

        Pedido pedido = new Pedido(
                UUID.randomUUID().toString(),
                request.cliente(),
                request.produto(),
                request.quantidade(),
                request.valorUnitario(),
                valorTotal,
                StatusPedido.PENDENTE,
                LocalDateTime.now()
        );

        pedidoProducer.publicar(pedido);

        return pedido;
    }

    private void validarPedido(PedidoRequest request) {

        if (request == null) {
            throw new PedidoInvalidoException(
                    "Os dados do pedido são obrigatórios"
            );
        }

        var erros = validator.validate(request);

        if (!erros.isEmpty()) {

            String mensagem = erros.stream()
                    .map(erro -> erro.getMessage())
                    .sorted()
                    .collect(Collectors.joining("; "));

            throw new PedidoInvalidoException(mensagem);
        }
    }
}