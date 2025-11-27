package com.enventuate.order.saga;

import com.enventuate.common.saga.OrderSagaData;
import io.eventuate.tram.sagas.orchestration.Saga;
import io.eventuate.tram.sagas.orchestration.SagaDefinition;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import io.eventuate.tram.sagas.orchestration.SagaBuilder;
import static io.eventuate.tram.sagas.orchestration.SagaDefinitionBuilder.step;


@Component
@RequiredArgsConstructor
public class OrderSaga implements Saga<OrderSagaData> {
    private final InventoryServiceProxy inventoryServiceProxy;
    private final PaymentServiceProxy paymentServiceProxy;
    private final ShippingServiceProxy shippingServiceProxy;

    private final SagaDefinition<OrderSagaData> sagaDefinition =
            step()
            .invokeParticipant(inventoryServiceProxy::reserveInventory)
            .withCompensation(inventoryServiceProxy::releaseInventory)
        .step()
            .invokeParticipant(paymentServiceProxy::processPayment)
            .withCompensation(paymentServiceProxy::refundPayment)
        .step()
            .invokeParticipant(shippingServiceProxy::shipOrder)
            .withCompensation(shippingServiceProxy::cancelShipment)
        .build();

    @Override
    public SagaDefinition<OrderSagaData> getSagaDefinition() {
        return sagaDefinition;
    }
}