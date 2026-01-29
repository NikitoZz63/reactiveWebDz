package spring.reactivewebdz;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }


    @ResponseStatus(value = HttpStatus.CREATED)
    @PostMapping
    public Mono<Order> createOrder(@RequestBody Order order) {
        return service.createOrder(order);
    }

    @GetMapping("/{id}")
    public Mono<Order> getById(@PathVariable int id) {
        return service.getById(id);
    }

    @GetMapping
    public Flux<Order> getAll() {
        return service.getAll();
    }

    @ResponseStatus(value = HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable int id) {
        service.deleteById(id);
    }

}
