package com.enventuate.shipping.api;

import com.enventuate.shipping.domain.Shipment;
import com.enventuate.shipping.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/shipments")
@RequiredArgsConstructor
public class ShippingController {
    private final ShipmentRepository shipmentRepository;

    @PostMapping
    public Shipment createShipment(@RequestBody Shipment shipment) {
        shipment.setStatus("PENDING");
        return shipmentRepository.save(shipment);
    }

    @GetMapping("/{orderId}")
    public Optional<Shipment> getByOrderId(@PathVariable Long orderId) {
        return shipmentRepository.findByOrderId(orderId);
    }

    @GetMapping
    public List<Shipment> getAll() {
        return shipmentRepository.findAll();
    }
} 