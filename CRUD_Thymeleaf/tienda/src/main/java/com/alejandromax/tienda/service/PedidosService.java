package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Pedidos;
import java.util.List;

public interface PedidosService {
    List<Pedidos> listarTodos();

    // Método para obtener el historial de compras
        List<Pedidos> listar();
        Pedidos obtenerPorId(Integer id);
        void crear(Pedidos pedido);
        void actualizar(Integer id, Pedidos pedido);
        void eliminar(Integer id);
}