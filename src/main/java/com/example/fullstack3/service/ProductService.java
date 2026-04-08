package com.example.fullstack3.service;

import com.example.fullstack3.model.ProductModel;
import com.example.fullstack3.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductModel> getAllProducts() {
        log.info("Auditoría: Se ha consultado el catálogo completo de inventario.");
        return productRepository.findAll();
    }

    public ProductModel createProduct(ProductModel product) {
        log.info("Auditoría: Registrando nuevo producto SKU: {} en Bodega ID: {}",
                product.getSku(), product.getWarehouseId());
        return productRepository.save(product);
    }

    public Optional<ProductModel> getProductById(Long id) {
        log.info("Auditoría: Consultando producto específico con ID: {}", id);
        return productRepository.findById(id);
    }

    public void deleteProduct(Long id) {
        log.info("Auditoría: Eliminando producto con ID: {}", id);
        productRepository.deleteById(id);
    }
}