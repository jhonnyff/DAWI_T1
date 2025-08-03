package com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MatriculaModel {
    private String nombre;
    private String email;
    private String nombre_curso;
    private int creditos;
}
