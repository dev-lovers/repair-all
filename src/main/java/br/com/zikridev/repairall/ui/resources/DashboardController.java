package br.com.zikridev.repairall.ui.resources;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.zikridev.repairall.services.ForecastService;
import br.com.zikridev.repairall.services.ProductService;

@Controller
@RequestMapping(value = "/")
@RequiredArgsConstructor
public class DashboardController {

    private final ForecastService forecastService;
    private final ProductService productService;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("forecasts", forecastService.findAllForecasts());
        model.addAttribute("totalProducts", productService.countTotalProducts()); 
        return "dashboard";
    }

    @PostMapping("/ui/forecast/calculate")
    public String calculateAndRefreshTable(Model model) {
        forecastService.calculateForecastsForNextMonth();
        model.addAttribute("forecasts", forecastService.findAllForecasts());
        
        return "dashboard :: forecastTable"; 
    }
}
