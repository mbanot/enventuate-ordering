package com.enventuate.order.saga;

import com.enventuate.common.saga.OrderSagaData;
import com.enventuate.common.saga.commands.ReleaseInventoryCommand;
import com.enventuate.common.saga.commands.ReserveInventoryCommand;
import io.eventuate.tram.commands.consumer.CommandWithDestination;
import io.eventuate.tram.commands.consumer.CommandWithDestinationBuilder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Component;

@Component
public class InventoryServiceProxy {
    public CommandWithDestination reserveInventory(OrderSagaData data) {
        return CommandWithDestinationBuilder.send(new ReserveInventoryCommand(
                data.getOrderId(), data.getSku(), data.getQuantity()
        )).to("inventoryService").build();
    }

    public CommandWithDestination releaseInventory(OrderSagaData data) {
        return CommandWithDestinationBuilder.send(new ReleaseInventoryCommand(
                data.getOrderId(), data.getSku(), data.getQuantity()
        )).to("inventoryService").build();
    }
} 