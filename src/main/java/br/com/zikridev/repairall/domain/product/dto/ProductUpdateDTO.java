package br.com.zikridev.repairall.domain.product.dto;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProductUpdateDTO(

    @Size(max = 50)
    String sku,

    @Size(max = 150)
    String name,

    @Size(max = 100)
    String category,

    @PositiveOrZero
    Double salesPrice,

    @Positive
    Integer safetyStock,

    @Positive
    Integer leadTimeDays,

    @PositiveOrZero
    Integer actualQuantity

) {

}
