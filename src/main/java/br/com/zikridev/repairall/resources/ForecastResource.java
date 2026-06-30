package br.com.zikridev.repairall.resources;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.zikridev.repairall.domain.forecast.dto.DemandForecastResponseDTO;
import br.com.zikridev.repairall.services.ForecastService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/api/forecast")
@RequiredArgsConstructor
public class ForecastResource {

    private final ForecastService forecastService;

    @PostMapping(value = "/calculate")
    public ResponseEntity<Void> calculateForecast() {
        forecastService.calculateForecastsForNextMonth();
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<DemandForecastResponseDTO>> getForecasts() {
        List<DemandForecastResponseDTO> list = forecastService.findAllForecasts();
        return ResponseEntity.ok().body(list);
    }
    
}
