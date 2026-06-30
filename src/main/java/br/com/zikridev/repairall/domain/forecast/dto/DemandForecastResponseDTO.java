package br.com.zikridev.repairall.domain.forecast.dto;

import java.time.LocalDate;
import java.time.ZonedDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.zikridev.repairall.domain.forecast.DemandForecast;
import br.com.zikridev.repairall.domain.product.dto.ProductResponseDTO;

public record DemandForecastResponseDTO(
        Long id,
        ProductResponseDTO product,
        String productSku,
        String productName,
        LocalDate targetDate,
        Integer forecastedQuantity,
        Double confidenceLevel,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ssXXX")
        ZonedDateTime calculationDate
) {
    public DemandForecastResponseDTO(DemandForecast entity) {
        this(
                entity.getId(),
                entity.getProduct() != null ? new ProductResponseDTO(entity.getProduct()) : null,
                entity.getProduct().getSku(),
                entity.getProduct().getName(),
                entity.getTargetDate(),
                entity.getForecastedQuantity(),
                entity.getConfidenceLevel(),
                entity.getCalculationDate()
        );
    }
}
