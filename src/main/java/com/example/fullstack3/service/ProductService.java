package com.example.fullstack3.service;

import com.example.fullstack3.model.Product;
import com.example.fullstack3.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    // Logger implementado para la "Caja de Cristal" (Trazabilidad auditable)
    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        log.info("Auditoría: Se ha consultado el catálogo completo de inventario.");
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        log.info("Auditoría: Registrando nuevo producto SKU: {} en Bodega ID: {}",
                product.getSku(), product.getWarehouseId());
        return productRepository.save(product);
    }
}