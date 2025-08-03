package com.cibertec.DAWI_T1_FERRE_JHONNY.infrastructure.jpa;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Matricula;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model.MatriculaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface MatriculaRepositoryJpa extends JpaRepository<Matricula, Long> {
    @Query(
            """
               SELECT new com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model.MatriculaModel(a.nombre, a.email, c.nombre, c.creditos)
                             FROM Matricula m
                             JOIN m.alumno a
                             JOIN m.curso c
                             WHERE a.email = :email
            """
    )
    public List<MatriculaModel> listarMatriculasPorEmail (@Param("email") String email);
}
