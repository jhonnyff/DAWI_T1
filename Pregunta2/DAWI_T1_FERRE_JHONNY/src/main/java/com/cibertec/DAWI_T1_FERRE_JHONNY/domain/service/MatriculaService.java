package com.cibertec.DAWI_T1_FERRE_JHONNY.domain.service;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model.MatriculaModel;

import java.util.List;

public interface MatriculaService {
    public List<MatriculaModel> listarMatriculasPorEmail(String email);
}
