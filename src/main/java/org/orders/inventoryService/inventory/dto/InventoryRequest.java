package org.orders.inventoryService.inventory.dto;

import java.util.List;
import java.util.UUID;

public record InventoryRequest(
        UUID orderId,
        List<InventoryItemRequest> items
) {
}
