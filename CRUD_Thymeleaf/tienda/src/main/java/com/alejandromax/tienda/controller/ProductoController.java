package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Producto;
import com.alejandromax.tienda.service.ProductoSevice;
import com.alejandromax.tienda.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos") // Plural para evitar choques
public class ProductoController {

    private final ProductoSevice productoService;
    private final CategoriaService categoriaService;

    // Inyectamos ambos servicios en el constructor
    public ProductoController(ProductoSevice productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    // Listar todos los productos (Brawlers)
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("productos", productoService.listar());
        return "productos"; // Nombre del HTML: productos.html
    }

    // Mostrar formulario para nuevo producto
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("producto", new Producto());
        // Cargamos las categorías para el select del formulario
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("modoEdicion", false);
        return "producto-formulario"; // Nombre del HTML: producto-formulario.html
    }

    // Guardar o Actualizar
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("producto") Producto producto,
                          BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categorias", categoriaService.listar());
            model.addAttribute("modoEdicion", producto.getIdProducto() != null);
            return "producto-formulario";
        }

        if (producto.getIdProducto() != null) {
            productoService.actualizar(producto.getIdProducto(), producto);
        } else {
            productoService.crear(producto);
        }
        return "redirect:/productos";
    }

    // Editar
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Integer id, Model model) {
        Producto producto = productoService.obtenerPorId(id);
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("modoEdicion", true);
        return "producto-formulario";
    }

    // Eliminar
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("idProducto") Integer idProducto) {
        try {
            productoService.eliminar(idProducto);
        } catch (Exception e) {
            return "redirect:/productos?error=true";
        }
        return "redirect:/productos";
    }
}