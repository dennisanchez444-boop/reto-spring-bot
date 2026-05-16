package com.krakedev.productos.controller;

import org.springframework.web.bind.annotation.*;

import com.krakedev.productos.entidades.Producto;
import com.krakedev.productos.services.ProductoService;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    // Inyección por constructor
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // 1. POST /productos
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoService.crear(producto);
    }

    // 2. GET /productos
    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    // 3. GET /productos/{codigo}
    @GetMapping("/{codigo}")
    public Producto buscarPorCodigo(@PathVariable int codigo) {
        return productoService.buscarPorCodigo(codigo);
    }

    // 4. PUT /productos/{codigo}
    @PutMapping("/{codigo}")
    public Producto actualizar(
            @PathVariable int codigo,
            @RequestBody Producto productoActualizado) {

        return productoService.actualizar(codigo, productoActualizado);
    }

    // 5. DELETE /productos/{codigo}
    @DeleteMapping("/{codigo}")
    public boolean eliminar(@PathVariable int codigo) {
        return productoService.eliminar(codigo);
    }
}