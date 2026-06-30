package br.com.zikridev.repairall.domain.forecast;

import java.time.LocalDate;
import java.time.ZonedDateTime;

import br.com.zikridev.repairall.domain.product.Product;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_demand_forecast")
@Getter
@NoArgsConstructor
public class DemandForecast {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false, foreignKey = @ForeignKey(name = "fk_forecast_product"))
    private Product product;

    @Column(name = "target_date", nullable = false)
    private LocalDate targetDate;

    @Column(name = "forecasted_quantity", nullable = false)
    private Integer forecastedQuantity;

    // Métrica de acurácia gerada pelo modelo
    @Column(name = "confidence_level", nullable = false)
    private Double confidenceLevel;

    @Column(name = "calculation_date", nullable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private ZonedDateTime calculationDate;

    public DemandForecast(Product product, LocalDate targetDate, Integer forecastedQuantity, Double confidenceLevel) {
        this.product = product;
        this.targetDate = targetDate;
        this.forecastedQuantity = forecastedQuantity;
        this.confidenceLevel = confidenceLevel;
        this.calculationDate = ZonedDateTime.now();
    }
    
}
