package com.cibertec.DAWI_T1_FERRE_JHONNY.domain.repository;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model.MatriculaModel;

import java.util.List;

public interface MatriculaRepository  {
    List<MatriculaModel> listarMatriculas(String email);
}
