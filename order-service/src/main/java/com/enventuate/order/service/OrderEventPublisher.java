package com.enventuate.order.service;

import com.enventuate.common.events.OrderStatusChangedEvent;
import io.eventuate.tram.events.publisher.DomainEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class OrderEventPublisher {
    private final DomainEventPublisher domainEventPublisher;

    public void publishOrderStatusChangedEvent(Long orderId, String status, String message) {
        domainEventPublisher.publish(
            "Order",
            orderId.toString(),
            Collections.singletonList(new OrderStatusChangedEvent(orderId, status, message))
        );
    }
} 