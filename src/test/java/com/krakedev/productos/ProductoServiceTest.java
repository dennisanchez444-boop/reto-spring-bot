package com.krakedev.productos;

import org.junit.jupiter.api.Test;

import com.krakedev.productos.entidades.Producto;
import com.krakedev.productos.services.ProductoService;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoServiceTest {

    // 1. Crear producto exitoso
    @Test
    void crearProductoExitoso() {

        ProductoService service = new ProductoService();

        Producto producto = new Producto("Laptop", 1, 1500.0, 10);

        Producto resultado = service.crear(producto);

        // Se espera que el producto se cree correctamente
        assertEquals(producto, resultado);
    }

    // 2. Crear producto duplicado
    @Test
    void crearProductoDuplicado() {

        ProductoService service = new ProductoService();

        Producto producto1 = new Producto("Laptop", 1, 1500.0, 10);
        Producto producto2 = new Producto("Mouse", 1, 50.0, 20);

        service.crear(producto1);

        Producto resultado = service.crear(producto2);

        // Se espera null porque el código ya existe
        assertNull(resultado);
    }

    // 3. Buscar producto existente
    @Test
    void buscarProductoExistente() {

        ProductoService service = new ProductoService();

        Producto producto = new Producto("Laptop", 1, 1500.0, 10);

        service.crear(producto);

        Producto resultado = service.buscarPorCodigo(1);

        // Se espera encontrar el producto
        assertEquals(producto, resultado);
    }

    // 4. Buscar producto no existente
    @Test
    void buscarProductoNoExistente() {

        ProductoService service = new ProductoService();

        Producto resultado = service.buscarPorCodigo(99);

        // Se espera null porque el producto no existe
        assertNull(resultado);
    }

    // 5. Listar productos
    @Test
    void listarProductos() {

        ProductoService service = new ProductoService();

        service.crear(new Producto("Laptop", 1, 1500.0, 10));
        service.crear(new Producto("Mouse", 2, 50.0, 20));

        int cantidad = service.listar().size();

        // Se espera que existan 2 productos en la lista
        assertEquals(2, cantidad);
    }

    // 6. Actualizar producto existente
    @Test
    void actualizarProductoExistente() {

        ProductoService service = new ProductoService();

        Producto producto = new Producto("Laptop", 1, 1500.0, 10);

        service.crear(producto);

        Producto actualizado = new Producto("Laptop Gamer", 1, 2000.0, 5);

        Producto resultado = service.actualizar(1, actualizado);

        // Se espera que el producto se actualice correctamente
        assertEquals("Laptop Gamer", resultado.getNombre());
        assertEquals(2000.0, resultado.getPrecio());
        assertEquals(5, resultado.getStock());
    }

    // 7. Actualizar producto no existente
    @Test
    void actualizarProductoNoExistente() {

        ProductoService service = new ProductoService();

        Producto actualizado = new Producto("Laptop Gamer", 1, 2000.0, 5);

        Producto resultado = service.actualizar(1, actualizado);

        // Se espera null porque el producto no existe
        assertNull(resultado);
    }

    // 8. Eliminar producto existente
    @Test
    void eliminarProductoExistente() {

        ProductoService service = new ProductoService();

        Producto producto = new Producto("Laptop", 1, 1500.0, 10);

        service.crear(producto);

        boolean resultado = service.eliminar(1);

        // Se espera true porque el producto fue eliminado
        assertTrue(resultado);
    }

    // 9. Eliminar producto no existente
    @Test
    void eliminarProductoNoExistente() {

        ProductoService service = new ProductoService();

        boolean resultado = service.eliminar(99);

        // Se espera false porque el producto no existe
        assertFalse(resultado);
    }
}