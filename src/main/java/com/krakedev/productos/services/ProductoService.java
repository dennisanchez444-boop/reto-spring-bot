package com.krakedev.productos.services;

import org.springframework.stereotype.Service;

import com.krakedev.productos.entidades.Producto;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private List<Producto> productos;

    public ProductoService() {
        productos = new ArrayList<>();
    }

    // 1. Crear producto
    public Producto crear(Producto producto) {

        for (Producto p : productos) {
            if (p.getCodigo() == producto.getCodigo()) {
                return null;
            }
        }

        productos.add(producto);
        return producto;
    }

    // 2. Listar productos
    public List<Producto> listar() {
        return productos;
    }

    // 3. Buscar por código
    public Producto buscarPorCodigo(int codigo) {

        for (Producto producto : productos) {
            if (producto.getCodigo() == codigo) {
                return producto;
            }
        }

        return null;
    }

    // 4. Actualizar producto
    public Producto actualizar(int codigo, Producto productoActualizado) {

        for (Producto producto : productos) {

            if (producto.getCodigo() == codigo) {

                producto.setNombre(productoActualizado.getNombre());
                producto.setPrecio(productoActualizado.getPrecio());
                producto.setStock(productoActualizado.getStock());

                return producto;
            }
        }

        return null;
    }

    // 5. Eliminar producto
    public boolean eliminar(int codigo) {

        for (Producto producto : productos) {

            if (producto.getCodigo() == codigo) {
                productos.remove(producto);
                return true;
            }
        }

        return false;
    }
}