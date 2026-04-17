package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Producto;
import java.util.List;

public interface ProductoSevice {
        List<Producto> listar();
        Producto obtenerPorId(Integer id);
        Producto crear(Producto producto);
        Producto actualizar(Integer id, Producto producto);
        void eliminar(Integer id);
}