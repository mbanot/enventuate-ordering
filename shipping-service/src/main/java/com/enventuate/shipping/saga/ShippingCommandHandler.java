package com.enventuate.shipping.saga;

import com.enventuate.common.saga.commands.CancelShipmentCommand;
import com.enventuate.common.saga.commands.ShipOrderCommand;
import com.enventuate.common.saga.commands.ShipOrderReply;
import com.enventuate.shipping.domain.Shipment;
import com.enventuate.shipping.repository.ShipmentRepository;
import io.eventuate.tram.commands.consumer.CommandHandlerReplyBuilder;
import io.eventuate.tram.commands.consumer.CommandHandlers;
import io.eventuate.tram.commands.consumer.CommandHandlersBuilder;
import io.eventuate.tram.commands.consumer.CommandMessage;
import io.eventuate.tram.messaging.common.Message;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ShippingCommandHandler {
    private final ShipmentRepository shipmentRepository;

    public CommandHandlers commandHandlers() {
        return CommandHandlersBuilder
                .fromChannel("shippingService")
                .onMessage(ShipOrderCommand.class, this::handleShipOrder)
                .onMessage(CancelShipmentCommand.class, this::handleCancelShipment)
                .build();
    }

    @Transactional
    public Message handleShipOrder(CommandMessage<ShipOrderCommand> cm) {
        ShipOrderCommand cmd = cm.getCommand();
        Shipment shipment = new Shipment();
        shipment.setOrderId(cmd.getOrderId());
        shipment.setStatus("SHIPPED");
        shipment.setTrackingNumber("TRK-" + cmd.getOrderId());
        shipmentRepository.save(shipment);
        return CommandHandlerReplyBuilder.withSuccess(new ShipOrderReply(true, "Shipped"));
    }

    @Transactional
    public Message handleCancelShipment(CommandMessage<CancelShipmentCommand> cm) {
        CancelShipmentCommand cmd = cm.getCommand();
        Optional<Shipment> shipmentOpt = shipmentRepository.findByOrderId(cmd.getOrderId());
        if (shipmentOpt.isPresent()) {
            Shipment shipment = shipmentOpt.get();
            shipment.setStatus("CANCELED");
            shipmentRepository.save(shipment);
        }
        return CommandHandlerReplyBuilder.withSuccess();
    }
} 