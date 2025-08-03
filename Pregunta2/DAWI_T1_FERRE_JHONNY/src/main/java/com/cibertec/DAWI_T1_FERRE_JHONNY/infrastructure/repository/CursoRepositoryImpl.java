package com.cibertec.DAWI_T1_FERRE_JHONNY.infrastructure.repository;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Curso;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.repository.CursoRepository;
import com.cibertec.DAWI_T1_FERRE_JHONNY.infrastructure.jpa.CursoRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CursoRepositoryImpl implements CursoRepository {
    private final CursoRepositoryJpa cursoRepositoryJpa;
    @Override
    public List<Curso> listCursos(String nombre) {
        return cursoRepositoryJpa.listCursos(nombre);
    }
}
