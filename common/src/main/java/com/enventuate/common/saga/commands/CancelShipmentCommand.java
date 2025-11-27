package com.enventuate.common.saga.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.eventuate.tram.commands.common.Command;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CancelShipmentCommand implements Command {
    private Long orderId;
} 