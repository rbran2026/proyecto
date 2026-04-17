package com.alejandromax.tienda.service;

import com.alejandromax.tienda.entity.Pedidos;
import com.alejandromax.tienda.exception.ResourceNotFoundException;
import com.alejandromax.tienda.repository.PedidosRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidosServiceImpl implements PedidosService{
        private final PedidosRepository pedidoRepository;

        public PedidosServiceImpl(PedidosRepository pedidoRepository) {
            this.pedidoRepository = pedidoRepository;
        }

        @Override
        public List<Pedidos> listarTodos() {
            return pedidoRepository.findAll();
        }

    @Override
    public List<Pedidos> listar() {
        return List.of();
    }

    @Override
        public Pedidos obtenerPorId(Integer id) {
            return pedidoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Pedido con ID no encontrado: " + id));
        }

        @Override
        public void crear(Pedidos pedido) {
            // Al ser nuevo, aseguramos que el ID sea nulo para que la DB genere el auto_increment
            pedido.setIdPedido(null);
            pedidoRepository.save(pedido);
        }

        @Override
        public void actualizar(Integer id, Pedidos pedido) {
            Pedidos existente = obtenerPorId(id);

            // Actualizamos los campos según tu tabla de SQL
            existente.setFechaPedido(pedido.getFechaPedido());
            existente.setTotalPedido(pedido.getTotalPedido());
            existente.setUsuario(pedido.getUsuario()); // Aquí se guarda la FK id_usuario

            pedidoRepository.save(existente);
        }

        @Override
        public void eliminar(Integer id) {
            if (!pedidoRepository.existsById(id)) {
                throw new ResourceNotFoundException("Pedido con ID no encontrado: " + id);
            }
            pedidoRepository.deleteById(id);
        }
    }
