package br.com.zikridev.repairall.domain.product.dto;

import br.com.zikridev.repairall.domain.product.Product;

public record ProductResponseDTO(

        Long id,
        String sku,
        String name,
        String category,
        Double salesPrice,
        Integer actualQuantity,
        Integer safetyStock,
        Integer leadTimeDays) {
    public ProductResponseDTO(Product p) {
        this(p.getId(), p.getSku(), p.getName(), p.getCategory(), p.getSalesPrice().doubleValue(),
                p.getActualQuantity(), p.getSafetyStock(), p.getLeadTimeDays());
    }
}
