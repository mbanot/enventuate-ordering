package com.enventuate.notification.listener;

import com.enventuate.common.events.OrderStatusChangedEvent;
import com.enventuate.notification.domain.Notification;
import com.enventuate.notification.repository.NotificationRepository;
import io.eventuate.tram.events.subscriber.DomainEventHandler;
import io.eventuate.tram.events.subscriber.DomainEventHandlers;
import io.eventuate.tram.events.subscriber.DomainEventHandlersBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderStatusChangedEventListener {
    private final NotificationRepository notificationRepository;

    public DomainEventHandlers domainEventHandlers() {
        return DomainEventHandlersBuilder
                .forAggregateType("Order")
                .onEvent(OrderStatusChangedEvent.class, this::handleOrderStatusChanged)
                .build();
    }

    private void handleOrderStatusChanged(String aggregateId, OrderStatusChangedEvent event) {
        Notification notification = new Notification();
        notification.setOrderId(event.getOrderId());
        notification.setMessage(event.getMessage());
        notification.setStatus(event.getStatus());
        notificationRepository.save(notification);
    }
} 