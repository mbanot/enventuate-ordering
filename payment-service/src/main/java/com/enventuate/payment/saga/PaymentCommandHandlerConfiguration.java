package com.enventuate.payment.saga;

import io.eventuate.tram.commands.consumer.CommandHandlers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentCommandHandlerConfiguration {
    @Bean
    public CommandHandlers paymentCommandHandlers(PaymentCommandHandler handler) {
        return handler.commandHandlers();
    }
} 