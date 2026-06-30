package br.com.zikridev.repairall.domain.product;

import java.math.BigDecimal;
import java.math.RoundingMode;

import br.com.zikridev.repairall.domain.product.dto.ProductUpdateDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_product")
@EqualsAndHashCode(of = "sku")
@NoArgsConstructor
@Getter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 100)
    private String category;

    @Column(name = "tb_sales_price", nullable = false)
    private BigDecimal salesPrice;

    @Column(name = "tb_actual_quantity", nullable = false)
    private Integer actualQuantity = 0;

    @Column(name = "tb_safety_stock", nullable = false)
    private Integer safetyStock;

    @Column(name = "tb_lead_time_days", nullable = false)
    private Integer leadTimeDays;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    public Product(String sku, String name, String category, BigDecimal salesPrice, Integer safetyStock, Integer leadTimeDays) {
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.salesPrice = salesPrice;
        this.safetyStock = safetyStock;
        this.leadTimeDays = leadTimeDays;
        this.isActive = Boolean.TRUE;
    }

    public void update(ProductUpdateDTO data) {
        this.name = data.name();
        this.category = data.category();
        this.salesPrice = BigDecimal.valueOf(data.salesPrice()).setScale(2, RoundingMode.HALF_UP);
        this.safetyStock = data.safetyStock();
        this.leadTimeDays = data.leadTimeDays();
        this.actualQuantity = data.actualQuantity();
        this.sku = data.sku();
    }

    public void delete() {
        this.isActive = false;
    }

    public void setActualQuantity(Integer actualQuantity) {
        this.actualQuantity = actualQuantity;
    }

}
