package com.cibertec.DAWI_T1_FERRE_JHONNY.infrastructure.repository;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model.MatriculaModel;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.repository.MatriculaRepository;
import com.cibertec.DAWI_T1_FERRE_JHONNY.infrastructure.jpa.MatriculaRepositoryJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MatriculaRepositoryImpl implements MatriculaRepository {
    private final MatriculaRepositoryJpa matriculaRepositoryJpa;
    @Override
    public List<MatriculaModel> listarMatriculas(String email) {
        return matriculaRepositoryJpa.listarMatriculasPorEmail(email);
    }
}
