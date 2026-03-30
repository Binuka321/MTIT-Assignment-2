package com.example.Inventory.Service;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class InventoryService {

    private final List<Inventory> inventories = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Inventory> getAllInventory() {
        return new ArrayList<>(inventories);
    }

    public Inventory saveInventory(Inventory inventory) {
        if (inventory.getId() == null) {
            inventory.setId(String.valueOf(idGenerator.getAndIncrement()));
        }
        inventories.add(inventory);
        return inventory;
    }
}