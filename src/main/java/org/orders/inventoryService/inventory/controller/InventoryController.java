package org.orders.inventoryService.inventory.controller;

import lombok.RequiredArgsConstructor;
import org.orders.inventoryService.inventory.dto.InventoryRequest;
import org.orders.inventoryService.inventory.dto.InventoryResponse;
import org.orders.inventoryService.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping("/reserve")
    public ResponseEntity<InventoryResponse> reserveInventory(
            @RequestBody InventoryRequest inventoryRequest
    ) {
        return ResponseEntity.ok(
                inventoryService.reserveInventory(
                        inventoryRequest
                )
        );
    }
}
