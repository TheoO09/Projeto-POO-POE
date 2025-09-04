package Consumers;


import Controller.EventBus;
import Events.PedidoCriadoEvent;

public class NotificationService {

    public NotificationService(EventBus eventBus) {
        eventBus.subscribe(PedidoCriadoEvent.class, this::handlePedidoCriado);
    }

    public void handlePedidoCriado(PedidoCriadoEvent event) {
        System.out.println(
                "[NOTIFICATION SERVICE] Recebido evento PedidoCriadoEvent. ID do Pedido: " + event.pedido().id()
        );
        System.out.println(
                "[NOTIFICATION SERVICE] Enviando e-mail de confirmação para o pedido de '" + event.pedido().nomeProduto() + "'."
        );
    }
}