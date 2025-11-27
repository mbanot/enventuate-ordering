package com.enventuate.notification.listener;

import io.eventuate.tram.events.subscriber.DomainEventHandlers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationEventListenerConfiguration {
    @Bean
    public DomainEventHandlers notificationDomainEventHandlers(OrderStatusChangedEventListener listener) {
        return listener.domainEventHandlers();
    }
} 