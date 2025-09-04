package Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class EventBus {

    private final Map<Class<?>, List<Consumer>> listeners = new HashMap<>();

    public <T> void subscribe(Class<T> eventType, Consumer<T> listener) {
        listeners.computeIfAbsent(eventType, key -> new ArrayList<>()).add(listener);
    }

    public <T> void publish(T event) {
        Class<?> eventType = event.getClass();
        System.out.println("[EVENT BUS] Publicando evento: " + eventType.getSimpleName());

        if (listeners.containsKey(eventType)) {
            listeners.get(eventType).forEach(listener -> {
                try {
                    listener.accept(event);
                } catch (Exception e) {
                    System.err.println("Erro ao processar evento por um listener: " + e.getMessage());
                }
            });
        }
    }
}
