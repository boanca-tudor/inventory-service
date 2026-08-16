package org.orders.inventoryService.inventory.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.orders.inventoryService.inventory.dto.InventoryItemRequest;
import org.orders.inventoryService.inventory.dto.InventoryRequest;
import org.orders.inventoryService.inventory.dto.InventoryResponse;
import org.orders.inventoryService.inventory.model.InventoryItem;
import org.orders.inventoryService.inventory.model.InventoryItemStatus;
import org.orders.inventoryService.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryResponse reserveInventory(
            InventoryRequest request
    ) {

        for (InventoryItemRequest item : request.items()) {

            InventoryItem inventoryItem =
                    inventoryRepository.findByProductId(
                                    item.productId()
                            )
                            .orElseThrow(() ->
                                    new RuntimeException(
                                            "Product not found"
                                    )
                            );

            if (inventoryItem.getAvailableQuantity()
                    < item.quantity()) {

                return new InventoryResponse(
                        InventoryItemStatus.OUT_OF_STOCK.name()
                );
            }

            inventoryItem.setAvailableQuantity(
                    inventoryItem.getAvailableQuantity()
                            - item.quantity()
            );

            inventoryItem.setUpdatedAt(
                    LocalDateTime.now()
            );
        }

        return new InventoryResponse(
                InventoryItemStatus.RESERVED.name()
        );
    }
}
