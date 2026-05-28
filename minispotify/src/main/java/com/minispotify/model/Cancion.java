package com.minispotify.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cancion implements Serializable {
    private Long id;
    private String nombre;
    private String artista;
    private String genero;
    private String duracion;
}
