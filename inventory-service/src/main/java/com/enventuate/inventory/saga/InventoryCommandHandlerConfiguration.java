package com.enventuate.inventory.saga;

import io.eventuate.tram.commands.consumer.CommandHandlers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InventoryCommandHandlerConfiguration {
    @Bean
    public CommandHandlers inventoryCommandHandlers(InventoryCommandHandler handler) {
        return handler.commandHandlers();
    }
} 