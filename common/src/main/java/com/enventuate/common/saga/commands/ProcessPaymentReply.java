package com.enventuate.common.saga.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProcessPaymentReply implements Serializable {
    private boolean success;
    private String message;
} 