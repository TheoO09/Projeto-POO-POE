import Consumers.InventoryService;
import Consumers.NotificationService;
import Controller.EventBus;
import Producers.OrderService;

public class Main {
            public static void main(String[] args) {
                EventBus eventBus = new EventBus();

                OrderService orderService = new OrderService(eventBus);
                InventoryService inventoryService = new InventoryService(eventBus);
                NotificationService notificationService = new NotificationService(eventBus);

                System.out.println("Aplicação iniciada. Consumidores estão ouvindo...\n");

                orderService.criarPedido("Notebook Gamer", 1, 5999.90);

                System.out.println("\nFluxo do pedido finalizado.");
            }
}