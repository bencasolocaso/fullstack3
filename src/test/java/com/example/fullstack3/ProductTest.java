package com.example.fullstack3;

import com.example.fullstack3.model.ProductModel;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductTest {

    @Test
    public void testCreacionDeProducto() {
        // Se valida que el modelo reciba y guarde correctamente los datos exigidos en el informe
        ProductModel producto = new ProductModel();
        producto.setSku("SKU-100");
        producto.setNombre("Mochila Ironside 45LT");
        producto.setWarehouseId(5L);

        assertEquals("SKU-100", producto.getSku());
        assertEquals("Mochila Ironside 45LT", producto.getNombre());
        assertEquals(5L, producto.getWarehouseId());
    }
}