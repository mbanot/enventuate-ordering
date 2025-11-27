package com.enventuate.inventory.saga;

import com.enventuate.common.saga.commands.ReleaseInventoryCommand;
import com.enventuate.common.saga.commands.ReserveInventoryCommand;
import com.enventuate.common.saga.commands.ReserveInventoryReply;
import com.enventuate.inventory.domain.InventoryItem;
import com.enventuate.inventory.repository.InventoryRepository;
import io.eventuate.tram.commands.consumer.CommandHandlerReplyBuilder;
import io.eventuate.tram.commands.consumer.CommandHandlers;
import io.eventuate.tram.commands.consumer.CommandMessage;
import io.eventuate.tram.commands.consumer.CommandHandlersBuilder;
import io.eventuate.tram.messaging.common.Message;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class InventoryCommandHandler {
    private final InventoryRepository inventoryRepository;

    public CommandHandlers commandHandlers() {
        return CommandHandlersBuilder
                .fromChannel("inventoryService")
                .onMessage(ReserveInventoryCommand.class, this::handleReserveInventory)
                .onMessage(ReleaseInventoryCommand.class, this::handleReleaseInventory)
                .build();
    }

    @Transactional
    public Message handleReserveInventory(CommandMessage<ReserveInventoryCommand> cm) {
        ReserveInventoryCommand cmd = cm.getCommand();
        Optional<InventoryItem> itemOpt = inventoryRepository.findBySku(cmd.getSku());
        if (itemOpt.isPresent()) {
            InventoryItem item = itemOpt.get();
            if (item.getQuantity() >= cmd.getQuantity()) {
                item.setQuantity(item.getQuantity() - cmd.getQuantity());
                inventoryRepository.save(item);
                return CommandHandlerReplyBuilder.withSuccess(new ReserveInventoryReply(true, "Reserved"));
            } else {
                return CommandHandlerReplyBuilder.withSuccess(new ReserveInventoryReply(false, "Insufficient stock"));
            }
        } else {
            return CommandHandlerReplyBuilder.withSuccess(new ReserveInventoryReply(false, "SKU not found"));
        }
    }

    @Transactional
    public Message handleReleaseInventory(CommandMessage<ReleaseInventoryCommand> cm) {
        ReleaseInventoryCommand cmd = cm.getCommand();
        Optional<InventoryItem> itemOpt = inventoryRepository.findBySku(cmd.getSku());
        if (itemOpt.isPresent()) {
            InventoryItem item = itemOpt.get();
            item.setQuantity(item.getQuantity() + cmd.getQuantity());
            inventoryRepository.save(item);
        }
        return CommandHandlerReplyBuilder.withSuccess();
    }
} 