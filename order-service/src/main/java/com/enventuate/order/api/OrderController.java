package com.enventuate.order.api;

import com.enventuate.order.domain.Order;
import com.enventuate.order.repository.OrderRepository;
import com.enventuate.order.service.OrderSagaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderRepository orderRepository;
    private final OrderSagaService orderSagaService;

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        order.setStatus("PENDING");
        Order saved = orderRepository.save(order);
        orderSagaService.startOrderSaga(saved);
        return saved;
    }

    @GetMapping("/{id}")
    public Optional<Order> getOrder(@PathVariable Long id) {
        return orderRepository.findById(id);
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
} 