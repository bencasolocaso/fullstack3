package com.example.fullstack3.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sku; // Identificador comercial único (Stock Keeping Unit)

    @Column(nullable = false)
    private String nombre;

    private Double precio;

    private Integer stock;

    @Column(name = "warehouse_id")
    private Long warehouseId; // ID de la bodega física para sincronización

    private String providerId; // Identificador del proveedor para trazabilidad ética

    // Constructor para inicialización rápida de datos de prueba
    public Product(String sku, String nombre, Double precio, Integer stock, Long warehouseId, String providerId) {
        this.sku = sku;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.warehouseId = warehouseId;
        this.providerId = providerId;
    }
}