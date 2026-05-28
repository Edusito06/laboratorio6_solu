package com.minispotify.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaylistItem implements Serializable {
    private LocalDateTime fechaAgregado;
    private String nombreCancion;
    private String artista;
    private String genero;
    private String duracion;
    private String estado;
}
