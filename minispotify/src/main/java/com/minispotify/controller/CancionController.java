package com.minispotify.controller;

import com.minispotify.model.Cancion;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/canciones")
public class CancionController {

    @GetMapping
    public String listaCanciones(HttpSession session, Model model) {
        List<Cancion> canciones = (List<Cancion>) session.getAttribute("canciones");
        if (canciones == null) {
            canciones = new ArrayList<>();
        }
        model.addAttribute("canciones", canciones);
        return "canciones/lista";
    }

    @GetMapping("/nueva")
    public String nuevaCancionForm() {
        return "canciones/form";
    }

    @PostMapping("/guardar")
    public String guardarCancion(@RequestParam String nombre,
                                  @RequestParam String artista,
                                  @RequestParam String genero,
                                  @RequestParam String duracion,
                                  HttpSession session) {
        List<Cancion> canciones = (List<Cancion>) session.getAttribute("canciones");
        if (canciones == null) {
            canciones = new ArrayList<>();
        }

        long nuevoId = canciones.size() + 1L;
        Cancion cancion = new Cancion(nuevoId, nombre, artista, genero, duracion);
        canciones.add(cancion);

        session.setAttribute("canciones", canciones);
        return "redirect:/canciones";
    }
}
