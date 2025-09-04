package Producers;

import Controller.EventBus;
import Events.PedidoCriadoEvent;
import model.Pedido;

import java.util.UUID;

public class OrderService {

    private final EventBus eventBus;

    public OrderService(EventBus eventBus) {
        this.eventBus = eventBus;
    }

    public Pedido criarPedido(String nomeProduto, int quantidade, double valor) {
        System.out.println("[ORDER SERVICE] Recebendo requisição para criar um novo pedido...");

        Pedido novoPedido = new Pedido(UUID.randomUUID().toString(), nomeProduto, quantidade, valor);
        System.out.println("[ORDER SERVICE] Pedido " + novoPedido.id() + " criado com sucesso.");

        PedidoCriadoEvent evento = new PedidoCriadoEvent(novoPedido);

        eventBus.publish(evento);

        return novoPedido;
    }
}