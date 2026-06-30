package br.com.zikridev.repairall.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.zikridev.repairall.domain.forecast.DemandForecast;

public interface DemandForecastRepository extends JpaRepository<DemandForecast, Long> {
    
    @Query("SELECT d FROM DemandForecast d JOIN FETCH d.product ORDER BY d.calculationDate DESC")
    List<DemandForecast> findAllWithProductOrderByCalculationDateDesc();
}
