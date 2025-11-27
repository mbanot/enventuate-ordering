package com.enventuate.common.saga.commands;

import io.eventuate.tram.commands.common.Command;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipOrderCommand implements Command {
    private Long orderId;
    private String address;
} 