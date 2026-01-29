package spring.reactivewebdz;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {

    Map<Integer, Order> orders = new ConcurrentHashMap<>();

    public Mono<Order> createOrder(Order order) {
        orders.put(order.getId(), order);
        return Mono.just(order);
    }

    public Mono<Order> getById(int id) {
        return Mono.just(orders.get(id));
    }

    public Flux<Order> getAll() {
        return Flux.fromIterable(orders.values());
    }

    public void deleteById(int id) {
        orders.remove(id);
    }

}
