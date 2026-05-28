package com.minispotify.controller;

import com.minispotify.model.PlaylistItem;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/historial")
public class HistorialController {

    @GetMapping
    public String verHistorial(HttpSession session, Model model) {
        List<PlaylistItem> historial = (List<PlaylistItem>) session.getAttribute("historial");
        if (historial == null) {
            historial = new ArrayList<>();
        }
        model.addAttribute("historial", historial);
        return "historial/lista";
    }

    @GetMapping("/detalle/{index}")
    public String verDetalle(@PathVariable int index, HttpSession session, Model model) {
        List<PlaylistItem> historial = (List<PlaylistItem>) session.getAttribute("historial");
        if (historial == null || index < 0 || index >= historial.size()) {
            return "redirect:/historial";
        }
        PlaylistItem item = historial.get(index);
        model.addAttribute("item", item);
        return "historial/detalle";
    }
}
