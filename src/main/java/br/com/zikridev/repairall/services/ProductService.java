package br.com.zikridev.repairall.services;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.Supplier;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import br.com.zikridev.repairall.domain.product.Product;
import br.com.zikridev.repairall.domain.product.dto.ProductRegisterDTO;
import br.com.zikridev.repairall.domain.product.dto.ProductResponseDTO;
import br.com.zikridev.repairall.domain.product.dto.ProductUpdateDTO;
import br.com.zikridev.repairall.repositories.ProductRepository;
import br.com.zikridev.repairall.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<ProductResponseDTO> findAll(Pageable pagination) {
        return productRepository.findAllByIsActiveTrue(pagination)
                .map(ProductResponseDTO::new);
    }

    @Transactional(readOnly = true)
    public Product findById(Long id) {
        return handleException(() -> {
            Product product = productRepository.findByIdAndIsActiveTrue(id)
                    .orElseThrow(() -> new EntityNotFoundException("ID " + id));

            return product;
        });
    }

    public long countTotalProducts() {
        return productRepository.countByIsActiveTrue();
    }

    @Transactional
    public Product insert(ProductRegisterDTO data) {
        var newProduct = new Product(
                data.sku(),
                data.name(),
                data.category(),
                BigDecimal.valueOf(data.salesPrice()).setScale(2, RoundingMode.HALF_UP),
                data.safetyStock(),
                data.leadTimeDays());

        return productRepository.save(newProduct);
    }

    @Transactional
    public Product update(Long id, ProductUpdateDTO data) {
        return handleException(() -> {
            var product = productRepository.findByIdAndIsActiveTrue(id)
                    .orElseThrow(() -> new EntityNotFoundException("ID " + String.valueOf(id)));

            product.update(data);
            return productRepository.save(product);
        });
    }

    @Transactional
    public void delete(Long id) {
        handleException(() -> {
            var product = productRepository.findByIdAndIsActiveTrue(id)
                    .orElseThrow(() -> new EntityNotFoundException("ID " + String.valueOf(id)));

            product.delete();
            productRepository.save(product);
        });
    }

    private <T> T handleException(Supplier<T> function) {
        try {
            return function.get();
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Produto não encontrado: " + e.getMessage());
        }
    }

    private void handleException(Runnable function) {
        try {
            function.run();
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Produto não encontrado: " + e.getMessage());
        }
    }

}
