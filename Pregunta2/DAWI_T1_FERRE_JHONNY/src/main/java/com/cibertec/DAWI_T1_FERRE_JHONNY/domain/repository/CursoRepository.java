package com.cibertec.DAWI_T1_FERRE_JHONNY.domain.repository;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Curso;

import java.util.List;

public interface CursoRepository {
    List<Curso> listCursos(String nombre);
}
