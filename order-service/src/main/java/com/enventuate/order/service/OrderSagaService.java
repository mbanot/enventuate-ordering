package com.enventuate.order.service;

import com.enventuate.common.saga.OrderSagaData;
import com.enventuate.order.domain.Order;
import com.enventuate.order.repository.OrderRepository;
import com.enventuate.order.saga.OrderSaga;
import io.eventuate.tram.sagas.orchestration.SagaInstanceFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderSagaService {
    private final SagaInstanceFactory sagaInstanceFactory;
    private final OrderSaga orderSaga;
    private final OrderRepository orderRepository;
    private final OrderEventPublisher orderEventPublisher;

    @Transactional
    public void startOrderSaga(Order order) {
        OrderSagaData sagaData = new OrderSagaData();
        sagaData.setOrderId(order.getId());
        sagaData.setSku(order.getSku());
        sagaData.setQuantity(order.getQuantity());
        sagaData.setPrice(order.getPrice());
        sagaData.setStatus(order.getStatus());
        sagaInstanceFactory.create(orderSaga, sagaData);
        order.setStatus("IN_PROGRESS");
        orderRepository.save(order);
        orderEventPublisher.publishOrderStatusChangedEvent(order.getId(), "IN_PROGRESS", "Order processing started");
    }

    public void publishOrderCompleted(Long orderId) {
        orderEventPublisher.publishOrderStatusChangedEvent(orderId, "COMPLETED", "Order completed successfully");
    }

    public void publishOrderFailed(Long orderId, String reason) {
        orderEventPublisher.publishOrderStatusChangedEvent(orderId, "FAILED", reason);
    }
} 