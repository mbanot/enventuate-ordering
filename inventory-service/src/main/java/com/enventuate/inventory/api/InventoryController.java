package com.enventuate.inventory.api;

import com.enventuate.inventory.domain.InventoryItem;
import com.enventuate.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryRepository inventoryRepository;

    @PostMapping
    public InventoryItem addInventory(@RequestBody InventoryItem item) {
        return inventoryRepository.save(item);
    }

    @GetMapping("/{sku}")
    public Optional<InventoryItem> getBySku(@PathVariable String sku) {
        return inventoryRepository.findBySku(sku);
    }

    @GetMapping
    public List<InventoryItem> getAll() {
        return inventoryRepository.findAll();
    }
} 