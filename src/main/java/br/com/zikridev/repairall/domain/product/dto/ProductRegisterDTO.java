package br.com.zikridev.repairall.domain.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record ProductRegisterDTO(

    @NotBlank
    @Size(max = 50)
    String sku,

    @NotBlank
    @Size(max = 150)
    String name,

    @NotBlank
    @Size(max = 100)
    String category,

    @NotNull
    @PositiveOrZero
    Double salesPrice,

    @NotNull
    @Positive
    Integer safetyStock,

    @NotNull
    @Positive
    Integer leadTimeDays

) {

}
