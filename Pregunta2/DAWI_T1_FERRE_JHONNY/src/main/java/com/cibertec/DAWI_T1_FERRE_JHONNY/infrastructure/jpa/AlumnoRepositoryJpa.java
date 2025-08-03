package com.cibertec.DAWI_T1_FERRE_JHONNY.infrastructure.jpa;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlumnoRepositoryJpa extends JpaRepository<Alumno, Long> {
}

