package Consumers;


import Controller.EventBus;
import Events.PedidoCriadoEvent;

public class InventoryService {

    public InventoryService(EventBus eventBus) {
        eventBus.subscribe(PedidoCriadoEvent.class, this::handlePedidoCriado);
    }

    public void handlePedidoCriado(PedidoCriadoEvent event) {
        System.out.println(
                "[INVENTORY SERVICE] Recebido evento PedidoCriadoEvent. ID do Pedido: " + event.pedido().id()
        );
        System.out.println(
                "[INVENTORY SERVICE] Dando baixa de " + event.pedido().quantidade() + " unidade(s) do produto '" + event.pedido().nomeProduto() + "' no estoque."
        );
    }
}