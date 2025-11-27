package com.enventuate.inventory.api;

import com.enventuate.inventory.domain.InventoryItem;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class InventoryControllerIntegrationTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddAndGetInventory() throws Exception {
        InventoryItem item = new InventoryItem();
        item.setSku("SKU-456");
        item.setQuantity(10);
        item.setPrice(new BigDecimal("5.99"));

        // Add inventory
        mockMvc.perform(post("/inventory")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists());

        // Get by SKU
        mockMvc.perform(get("/inventory/SKU-456"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sku").value("SKU-456"));
    }
} 