package br.com.zikridev.repairall.ui.resources;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.zikridev.repairall.domain.product.dto.ProductRegisterDTO;
import br.com.zikridev.repairall.services.ProductService;

@Controller
@RequestMapping(value = "/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public String productsPage(Model model) {
        var products = productService.findAll(PageRequest.of(0, 50));
        model.addAttribute("products", products.getContent());
        model.addAttribute("pageTitle", "Gestão de Produtos");
        return "products"; 
    }

    @PostMapping("/add")
    public String addProduct(ProductRegisterDTO data) {
        productService.insert(data);
        return "redirect:/products";
    }
}
