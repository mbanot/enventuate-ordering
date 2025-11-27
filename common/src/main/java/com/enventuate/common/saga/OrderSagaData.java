package com.enventuate.common.saga;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderSagaData {
    private Long orderId;
    private String sku;
    private int quantity;
    private BigDecimal price;
    private Long paymentId;
    private Long shipmentId;
    private String status;
} 