package com.cibertec.DAWI_T1_FERRE_JHONNY.infrastructure.jpa;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CursoRepositoryJpa extends JpaRepository<Curso, Long> {
    @Query(value = """
        select 
                id, 
                nombre, 
                creditos
        from curso 
        where nombre LIKE :nombre% """,
            nativeQuery = true)
    List<Curso> listCursos(@Param("nombre") String nombre);
}