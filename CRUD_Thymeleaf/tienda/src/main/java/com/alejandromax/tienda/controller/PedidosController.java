package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Pedidos;
import com.alejandromax.tienda.service.PedidosService;
import com.alejandromax.tienda.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pedidos")
public class PedidosController {
        private final PedidosService pedidoService;
        private final UsuarioService usuarioService;

        public PedidosController(PedidosService pedidoService, UsuarioService usuarioService) {
            this.pedidoService = pedidoService;
            this.usuarioService = usuarioService;
        }

        // Listar todos los pedidos (fecha_pedido, total_pedido, id_usuario)
        @GetMapping
        public String lista(Model model) {
            model.addAttribute("pedidos", pedidoService.listar());
            return "pedidos";
        }

        // Mostrar formulario para nuevo pedido
        @GetMapping("/nuevo")
        public String mostrarFormularioNuevo(Model model) {
            model.addAttribute("pedido", new Pedidos());
            // Listamos usuarios para el <select> del id_usuario
            model.addAttribute("usuarios", usuarioService.listar());
            model.addAttribute("modoEdicion", false);
            return "pedido-formulario";
        }

        // Guardar o Actualizar
        @PostMapping("/guardar")
        public String guardar(@Valid @ModelAttribute("pedido") Pedidos pedido,
                              BindingResult result, Model model) {

            if (result.hasErrors()) {
                model.addAttribute("usuarios", usuarioService.listar());
                model.addAttribute("modoEdicion", pedido.getIdPedido() != null);
                return "pedido-formulario";
            }

            if (pedido.getIdPedido() != null) {
                pedidoService.actualizar(pedido.getIdPedido(), pedido);
            } else {
                pedidoService.crear(pedido);
            }
            return "redirect:/pedidos";
        }

        // Editar por ID
        @GetMapping("/editar/{id}")
        public String mostrarFormularioEditar(@PathVariable("id") Integer id, Model model) {
            Pedidos pedido = pedidoService.obtenerPorId(id);
            model.addAttribute("pedido", pedido);
            model.addAttribute("usuarios", usuarioService.listar());
            model.addAttribute("modoEdicion", true);
            return "pedido-formulario";
        }

        // Eliminar por id_pedido
        @PostMapping("/eliminar")
        public String eliminar(@RequestParam("idPedido") Integer idPedido) {
            try {
                pedidoService.eliminar(idPedido);
            } catch (Exception e) {
                return "redirect:/pedidos?error=true";
            }
            return "redirect:/pedidos";
        }
    }
