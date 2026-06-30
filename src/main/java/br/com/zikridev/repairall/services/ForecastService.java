package br.com.zikridev.repairall.services;

import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.zikridev.repairall.domain.forecast.DemandForecast;
import br.com.zikridev.repairall.domain.forecast.dto.DemandForecastResponseDTO;
import br.com.zikridev.repairall.domain.product.Product;
import br.com.zikridev.repairall.repositories.DemandForecastRepository;
import br.com.zikridev.repairall.repositories.InventoryMovementRepository;
import br.com.zikridev.repairall.repositories.InventoryMovementRepository.AggregatedConsumptionHistoryProjection;
import br.com.zikridev.repairall.repositories.ProductRepository;
import br.com.zikridev.repairall.util.LinearRegressionPredictor;
import br.com.zikridev.repairall.util.LinearRegressionPredictor.DataPoint;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ForecastService {

    private final ProductRepository productRepository;
    private final InventoryMovementRepository inventoryMovementRepository;
    private final DemandForecastRepository demandForecastRepository;

    @Transactional
    public void calculateForecastsForNextMonth() {
        List<Product> products = productRepository.findAll();

        // Analisar os últimos 6 meses para projetar o próximo
        ZonedDateTime deadline = ZonedDateTime.now().minusMonths(6); 
        
        List<AggregatedConsumptionHistoryProjection> generalHistory = 
                inventoryMovementRepository.searchAggregatedConsumptionHistory(deadline);

        for (Product product : products) {
            List<AggregatedConsumptionHistoryProjection> productHistory = generalHistory.stream()
                    .filter(h -> h.getProductId().equals(product.getId()))
                    .toList();

            if (productHistory.isEmpty()) continue;

            // Transforma o histórico (Ano-Mês) em pontos ordenados (X, Y) para a regressão
            List<DataPoint> points = new ArrayList<>();
            for (int i = 0; i < productHistory.size(); i++) {
                double quantityAppeared = productHistory.get(i).getTotalQuantity().doubleValue();
                points.add(new DataPoint(i + 1, quantityAppeared));
            }

            // Executa a inferência matemática
            double predictionResult = LinearRegressionPredictor.forecastNextPeriod(points);
            int forecastedQuantity = (int) Math.round(predictionResult);

            // Define a acurácia simulada (Mapeada pelo tamanho da amostra histórica)
            double confidenceLevel = points.size() >= 3 ? 0.75 : 0.50;

            // Salva a projeção para o primeiro dia do próximo mês
            LocalDate targetDate = LocalDate.now().plusMonths(1).withDayOfMonth(1);
            
            DemandForecast forecast = new DemandForecast(product, targetDate, forecastedQuantity, confidenceLevel);
            demandForecastRepository.save(forecast);
        }
    }

    @Transactional(readOnly = true)
    public List<DemandForecastResponseDTO> findAllForecasts() {
        return demandForecastRepository.findAllWithProductOrderByCalculationDateDesc()
                .stream()
                .map(DemandForecastResponseDTO::new)
                .toList();
    }

}
