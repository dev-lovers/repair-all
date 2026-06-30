package br.com.zikridev.repairall.domain.stock;

import java.time.ZonedDateTime;

import br.com.zikridev.repairall.domain.product.Product;
import br.com.zikridev.repairall.domain.stock.enums.MovementType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_inventory_movement", indexes = {
    @Index(name = "idx_mov_product_data", columnList = "product_id, timestamp")
})
@EqualsAndHashCode(of = "id")
@NoArgsConstructor
@Getter
public class InventoryMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false, foreignKey = @ForeignKey(name = "fk_movement_product"))
    private Product product;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private MovementType type;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false, columnDefinition = "TIMESTAMP WITH TIME ZONE")
    private ZonedDateTime timestamp;

    @Column(length = 255)
    private String note;

    public InventoryMovement(Product product, MovementType type, Integer quantity, String note) {
        this.product = product;
        this.type = type;
        this.quantity = quantity;
        this.timestamp = ZonedDateTime.now();
        this.note = note;
    }

}
