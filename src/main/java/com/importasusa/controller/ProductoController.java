package com.importasusa.controller;

import com.importasusa.model.Producto;
import com.importasusa.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Recibe solicitudes HTTP y conecta los formularios con el servicio. */
@Controller
public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/productos";
    }

    @GetMapping("/productos")
    public String listar(@RequestParam(defaultValue = "") String buscar, Model model) {
        var productos = service.listar(buscar);
        var inventario = service.listar("");
        model.addAttribute("productos", productos);
        model.addAttribute("buscar", buscar);
        model.addAttribute("total", inventario.size());
        model.addAttribute("unidades", inventario.stream().mapToLong(Producto::getCantidad).sum());
        return "lista";
    }

    @GetMapping("/productos/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "formulario";
    }

    @GetMapping("/productos/{id}/editar")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("producto", service.consultar(id));
        model.addAttribute("idEdicion", id);
        return "formulario";
    }

    @PostMapping({"/productos/guardar", "/productos/{id}/guardar"})
    public String guardar(@PathVariable(required = false) Integer id,
            @Valid @ModelAttribute("producto") Producto producto,
            BindingResult errores, Model model, RedirectAttributes redirect) {
        if (errores.hasErrors()) {
            model.addAttribute("idEdicion", id);
            return "formulario";
        }
        service.guardar(id, producto);
        redirect.addFlashAttribute("mensaje", "Producto guardado correctamente.");
        return "redirect:/productos";
    }

    @PostMapping("/productos/{id}/eliminar")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirect) {
        service.eliminar(id);
        redirect.addFlashAttribute("mensaje", "Producto eliminado correctamente.");
        return "redirect:/productos";
    }
}
