package com.minispotify.controller;

import com.minispotify.model.Cancion;
import com.minispotify.model.PlaylistItem;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/playlist")
public class PlaylistController {

    @GetMapping
    public String verPlaylist(HttpSession session, Model model) {
        List<Cancion> canciones = (List<Cancion>) session.getAttribute("canciones");
        if (canciones == null) {
            canciones = new ArrayList<>();
        }

        List<PlaylistItem> playlist = (List<PlaylistItem>) session.getAttribute("playlist");
        if (playlist == null) {
            playlist = new ArrayList<>();
        }

        // Construir lista de nombres de canciones ya agregadas (estado Agregado)
        List<String> cancionesEnPlaylist = new ArrayList<>();
        for (PlaylistItem item : playlist) {
            if (item.getEstado().equals("Agregado")) {
                cancionesEnPlaylist.add(item.getNombreCancion());
            }
        }

        // Filtrar solo las que están en estado Agregado para mostrar en la playlist
        List<PlaylistItem> playlistActiva = new ArrayList<>();
        for (PlaylistItem item : playlist) {
            if (item.getEstado().equals("Agregado")) {
                playlistActiva.add(item);
            }
        }

        model.addAttribute("canciones", canciones);
        model.addAttribute("playlist", playlistActiva);
        model.addAttribute("cancionesEnPlaylist", cancionesEnPlaylist);
        return "playlist/vista";
    }

    @PostMapping("/agregar/{id}")
    public String agregarCancion(@PathVariable Long id, HttpSession session) {
        List<Cancion> canciones = (List<Cancion>) session.getAttribute("canciones");
        if (canciones == null) {
            canciones = new ArrayList<>();
        }

        List<PlaylistItem> playlist = (List<PlaylistItem>) session.getAttribute("playlist");
        if (playlist == null) {
            playlist = new ArrayList<>();
        }

        List<PlaylistItem> historial = (List<PlaylistItem>) session.getAttribute("historial");
        if (historial == null) {
            historial = new ArrayList<>();
        }

        // Buscar la cancion por id
        Cancion cancionEncontrada = null;
        for (Cancion c : canciones) {
            if (c.getId().equals(id)) {
                cancionEncontrada = c;
                break;
            }
        }

        if (cancionEncontrada == null) {
            return "redirect:/playlist";
        }

        // Verificar que no este ya en la playlist activa
        boolean yaExiste = false;
        for (PlaylistItem item : playlist) {
            if (item.getNombreCancion().equals(cancionEncontrada.getNombre()) &&
                item.getEstado().equals("Agregado")) {
                yaExiste = true;
                break;
            }
        }

        if (yaExiste) {
            return "redirect:/playlist";
        }

        // Crear el item y agregarlo a playlist e historial
        PlaylistItem nuevoItem = new PlaylistItem(
                LocalDateTime.now(),
                cancionEncontrada.getNombre(),
                cancionEncontrada.getArtista(),
                cancionEncontrada.getGenero(),
                cancionEncontrada.getDuracion(),
                "Agregado"
        );

        playlist.add(nuevoItem);
        historial.add(nuevoItem);

        session.setAttribute("playlist", playlist);
        session.setAttribute("historial", historial);

        return "redirect:/playlist";
    }

    @PostMapping("/eliminar")
    public String eliminarCancion(@RequestParam String nombre, HttpSession session) {
        List<PlaylistItem> playlist = (List<PlaylistItem>) session.getAttribute("playlist");
        if (playlist == null) {
            return "redirect:/playlist";
        }

        List<PlaylistItem> historial = (List<PlaylistItem>) session.getAttribute("historial");
        if (historial == null) {
            historial = new ArrayList<>();
        }

        // Cambiar estado a Eliminado en playlist
        for (PlaylistItem item : playlist) {
            if (item.getNombreCancion().equals(nombre) && item.getEstado().equals("Agregado")) {
                item.setEstado("Eliminado");
                break;
            }
        }

        // Cambiar estado a Eliminado en historial
        for (PlaylistItem item : historial) {
            if (item.getNombreCancion().equals(nombre) && item.getEstado().equals("Agregado")) {
                item.setEstado("Eliminado");
                break;
            }
        }

        session.setAttribute("playlist", playlist);
        session.setAttribute("historial", historial);

        return "redirect:/playlist";
    }
}
