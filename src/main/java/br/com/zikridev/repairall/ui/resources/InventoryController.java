package br.com.zikridev.repairall.ui.resources;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.zikridev.repairall.domain.stock.dto.MovementRequestDTO;
import br.com.zikridev.repairall.services.InventoryService;
import br.com.zikridev.repairall.services.ProductService;

@Controller
@RequestMapping(value = "/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;
    private final ProductService productService;

    @GetMapping
    public String inventoryPage(Model model) {
        var products = productService.findAll(PageRequest.of(0, 50));
        model.addAttribute("products", products.getContent());
        model.addAttribute("pageTitle", "Movimentações de Estoque");
        return "inventory";
    }

    @PostMapping("/movement")
    public String registerMovement(MovementRequestDTO request) {
        inventoryService.registerMovement(request);
        return "redirect:/inventory";
    }
}
