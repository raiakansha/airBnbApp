package com.akansha.projects.airBnbApp.controller;

import com.akansha.projects.airBnbApp.dto.InventoryDto;
import com.akansha.projects.airBnbApp.dto.request.UpdateInventoryRequestDto;
import com.akansha.projects.airBnbApp.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/inventories")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/rooms/{roomId}")
    public ResponseEntity<List<InventoryDto>> getAllInventories(@PathVariable Long roomId){

        return ResponseEntity.ok(inventoryService.getAllInventories(roomId));
    }

    @PatchMapping("/rooms/{roomId}")
    public ResponseEntity<List<InventoryDto>> updateInventory(@PathVariable Long roomId, @RequestBody UpdateInventoryRequestDto updateInventoryRequestDto){
        inventoryService.updateInventory(roomId, updateInventoryRequestDto);
        return ResponseEntity.noContent().build();
    }
}
