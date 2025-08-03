package com.cibertec.DAWI_T1_FERRE_JHONNY.application.usercase;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Curso;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.repository.CursoRepository;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoServiceImpl implements CursoService {
    private final CursoRepository cursoRepository;
    @Override
    public List<Curso> listCursos(String nombre) {
        return cursoRepository.listCursos(nombre);
    }
}
