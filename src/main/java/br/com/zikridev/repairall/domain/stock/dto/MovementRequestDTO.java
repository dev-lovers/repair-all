package br.com.zikridev.repairall.domain.stock.dto;

import br.com.zikridev.repairall.domain.stock.enums.MovementType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record MovementRequestDTO(
        @NotNull Long productId,
        @NotNull MovementType type,
        @NotNull @Min(1) Integer quantity,
        String note) {
}
