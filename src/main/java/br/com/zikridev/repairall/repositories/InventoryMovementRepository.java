package br.com.zikridev.repairall.repositories;

import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.zikridev.repairall.domain.stock.InventoryMovement;

public interface InventoryMovementRepository extends JpaRepository<InventoryMovement, Long> {

    interface AggregatedConsumptionHistoryProjection {
        Long getProductId();

        String getYearMonth();

        Long getTotalQuantity();
    }

    @Query(value = """
            SELECT m.product_id as productId,
                   to_char(m.timestamp, 'YYYY-MM') as yearMonth,
                   SUM(m.quantity) as totalQuantity
            FROM tb_inventory_movement m
            WHERE m.type IN ('SERVICE_ORDER_OUTPUT', 'DAMAGE_ISSUE', 'LOSS_ISSUE')
              AND m.timestamp >= :deadline
            GROUP BY m.product_id, to_char(m.timestamp, 'YYYY-MM')
            ORDER BY yearMonth ASC
            """, nativeQuery = true)
    List<AggregatedConsumptionHistoryProjection> searchAggregatedConsumptionHistory(
            @Param("deadline") ZonedDateTime deadline);
}
