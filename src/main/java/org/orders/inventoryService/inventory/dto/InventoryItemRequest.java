package org.orders.inventoryService.inventory.dto;

import java.util.UUID;

public record InventoryItemRequest(
        UUID productId,
        Integer quantity
) {
}
