package com.enventuate.shipping.api;

import com.enventuate.shipping.domain.Shipment;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class ShippingControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateAndGetShipment() throws Exception {
        Shipment shipment = new Shipment();
        shipment.setOrderId(200L);
        shipment.setStatus("PENDING");
        shipment.setTrackingNumber("TRK-200");

        // Create shipment
        mockMvc.perform(post("/shipments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(shipment)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists());

        // Get by orderId
        mockMvc.perform(get("/shipments/200"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.orderId").value(200));
    }
} 