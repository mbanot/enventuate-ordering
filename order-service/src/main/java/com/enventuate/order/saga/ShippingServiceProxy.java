package com.enventuate.order.saga;

import com.enventuate.common.saga.OrderSagaData;
import com.enventuate.common.saga.commands.ShipOrderCommand;
import com.enventuate.common.saga.commands.CancelShipmentCommand;
import io.eventuate.tram.commands.consumer.CommandWithDestination;
import io.eventuate.tram.commands.consumer.CommandWithDestinationBuilder;
import org.springframework.stereotype.Component;

@Component
public class ShippingServiceProxy {

    private static final String SHIPPING_SERVICE_CHANNEL = "shippingService";

    public CommandWithDestination shipOrder(OrderSagaData data) {
        return CommandWithDestinationBuilder
                .send(new ShipOrderCommand(data.getOrderId(),  "123 Main St, City, Country"))
                .to(SHIPPING_SERVICE_CHANNEL)
                .build();
    }

    public CommandWithDestination cancelShipment(OrderSagaData data) {
        return CommandWithDestinationBuilder
                .send(new CancelShipmentCommand(data.getOrderId()))
                .to(SHIPPING_SERVICE_CHANNEL)
                .build();
    }
}