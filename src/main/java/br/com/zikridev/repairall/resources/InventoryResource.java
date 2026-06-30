package br.com.zikridev.repairall.resources;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.zikridev.repairall.domain.stock.dto.MovementRequestDTO;
import br.com.zikridev.repairall.services.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/inventory")
@RequiredArgsConstructor
public class InventoryResource {

    private final InventoryService inventoryService;

    @PostMapping(value = "/movement")
    public ResponseEntity<Void> registerMovement(@RequestBody @Valid MovementRequestDTO request) {
        inventoryService.registerMovement(request);
        return ResponseEntity.noContent().build();
    }
}