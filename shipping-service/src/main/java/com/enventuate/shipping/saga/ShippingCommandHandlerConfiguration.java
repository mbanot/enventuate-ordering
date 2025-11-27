package com.enventuate.shipping.saga;

import io.eventuate.tram.commands.consumer.CommandHandlers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ShippingCommandHandlerConfiguration {
    @Bean
    public CommandHandlers shippingCommandHandlers(ShippingCommandHandler handler) {
        return handler.commandHandlers();
    }
} 