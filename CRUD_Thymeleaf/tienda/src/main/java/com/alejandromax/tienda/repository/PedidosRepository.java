package com.alejandromax.tienda.repository;

import com.alejandromax.tienda.entity.Pedidos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidosRepository extends JpaRepository<Pedidos, Integer> {
    // Al extender JpaRepository, ya tienes toda la magia del CRUD lista
}