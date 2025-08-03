package com.cibertec.DAWI_T1_FERRE_JHONNY.domain.service;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Curso;

import java.util.List;

public interface CursoService {
    List<Curso> listCursos(String nombre);
}
