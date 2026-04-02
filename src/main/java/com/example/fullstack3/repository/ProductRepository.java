package com.example.fullstack3.repository;

import com.example.fullstack3.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Método personalizado que justifica la "Sincronización Multibodega" del informe
    List<Product> findByWarehouseId(Long warehouseId);
}