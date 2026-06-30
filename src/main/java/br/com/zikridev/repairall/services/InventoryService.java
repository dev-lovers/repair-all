package br.com.zikridev.repairall.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.zikridev.repairall.domain.product.Product;
import br.com.zikridev.repairall.domain.stock.InventoryMovement;
import br.com.zikridev.repairall.domain.stock.dto.MovementRequestDTO;
import br.com.zikridev.repairall.domain.stock.enums.MovementType;
import br.com.zikridev.repairall.repositories.InventoryMovementRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductService productService;
    private final InventoryMovementRepository movementRepository;

    @Transactional
    public void registerMovement(MovementRequestDTO request) {
        Product product = productService.findById(request.productId());

        int currentQuantity = product.getActualQuantity() != null ? product.getActualQuantity() : 0;
        int updatedQuantity = calculateNewQuantity(currentQuantity, request.quantity(), request.type());

        // Evitar estoque negativo em saídas
        if (updatedQuantity < 0) {
            throw new IllegalArgumentException("Estoque insuficiente para realizar esta saída.");
        }

        product.setActualQuantity(updatedQuantity);

        InventoryMovement movement = new InventoryMovement(
                product, 
                request.type(), 
                request.quantity(), 
                request.note()
        );

        movementRepository.save(movement);
    }

    private int calculateNewQuantity(int currentQuantity, int movementQuantity, MovementType type) {
        if (type == MovementType.PURCHASE_ENTRY || type == MovementType.RETURN_ENTRY || type == MovementType.INVENTORY_ADJUSTMENT) {
            return currentQuantity + movementQuantity;
        }
        
        if (type == MovementType.SERVICE_ORDER_OUTPUT || type == MovementType.DAMAGE_ISSUE || type == MovementType.LOSS_ISSUE) {
            return currentQuantity - movementQuantity;
        }
        
        return currentQuantity;
    }
}