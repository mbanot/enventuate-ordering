package com.enventuate.order.saga;

import com.enventuate.common.saga.OrderSagaData;
import com.enventuate.common.saga.commands.ProcessPaymentCommand;
import com.enventuate.common.saga.commands.RefundPaymentCommand;
import io.eventuate.tram.commands.consumer.CommandWithDestination;
import io.eventuate.tram.commands.consumer.CommandWithDestinationBuilder;
import org.springframework.stereotype.Component;

@Component
public class PaymentServiceProxy {
    public CommandWithDestination processPayment(OrderSagaData data) {
        return CommandWithDestinationBuilder.send(new ProcessPaymentCommand(
                data.getOrderId(), data.getPrice()
        )).to("paymentService").build();
    }

    public CommandWithDestination refundPayment(OrderSagaData data) {
        return CommandWithDestinationBuilder.send(new RefundPaymentCommand(
                data.getOrderId(), data.getPrice()
        )).to("paymentService").build();
    }
} 