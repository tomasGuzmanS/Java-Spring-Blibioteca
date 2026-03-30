package com.example.bibliotecaduoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //Genera getters, setters, toString, equals, hashcode y un constructor con los campos requeridos
@AllArgsConstructor // genera contructor con todos los campos
@NoArgsConstructor // genera constructos vacio

public class Libro {
    
    private  int id;
    private String isbn;
    private String titulo;
    private String editorial;
    private int fechaPublicacion;
    private String autor;


}
