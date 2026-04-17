package com.alejandromax.tienda.controller;

import com.alejandromax.tienda.entity.Categoria;
import com.alejandromax.tienda.exception.ResourceNotFoundException;
import com.alejandromax.tienda.service.CategoriaService;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@Validated
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // Método para listar los registros
    @GetMapping("") // O simplemente @GetMapping sin nada
    public String lista(Model model) {
        // ... tu lógica
        return "categorias";
    }

    // Método para abrir una vista
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("categoria", new Categoria());
        model.addAttribute("modeEdicion", false);
        return "categoria-formulario";
    }

    // Método para crear un nuevo categoria
    @PostMapping("/guardar")
    public String crear(@Valid @ModelAttribute("categoria") Categoria categoria, Model model, BindingResult result) {

        if (result.hasErrors()) {
            model.addAttribute("modeEdicion", false);
            return "categora-formulario";
        }

        categoriaService.crear(categoria);
        return "redirect:/categoria";
    }

    // MÉTODO PARA ELIMINAR DESDE LA TABLA
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam("idCategoria") Integer idCategoria) {
        try {
            categoriaService.eliminar(idCategoria);
        } catch (Exception e) {
            return "redirect:/categoria?error=true";
        }
        return "redirect:/categoria";
    }

    // MÉTODO PARA CARGAR DATOS EN EL FORMULARIO (EDITAR)
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable("id") Integer id, Model model) {
        try {
            Categoria categoria = categoriaService.obtenerPorId(id);
            model.addAttribute("categoria", categoria);
            model.addAttribute("modoEdicion", true); // Esto cambia el título a "EDITAR USUARIO"
            return "categoria-formulario"; // El nombre de tu HTML del formulario
        } catch (Exception e) {
            return "redirect:/categoria";
        }
    }
}