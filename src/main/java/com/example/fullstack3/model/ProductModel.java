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
public class ProductModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false)
    private String nombre;

    private Double precio;

    private Integer stock;

    @Column(name = "warehouse_id")
    private Long warehouseId;

    private String providerId;

    public ProductModel(String sku, String nombre, Double precio, Integer stock, Long warehouseId, String providerId) {
        this.sku = sku;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.warehouseId = warehouseId;
        this.providerId = providerId;
    }

}