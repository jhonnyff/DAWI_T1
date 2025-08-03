package com.cibertec.DAWI_T1_FERRE_JHONNY.application.usercase;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model.MatriculaModel;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.repository.MatriculaRepository;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.service.MatriculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatriculaServiceImpl implements MatriculaService {
    private final MatriculaRepository matriculaRepository;
    @Override
    public List<MatriculaModel> listarMatriculasPorEmail(String email) {
        return matriculaRepository.listarMatriculas(email);
    }
}
