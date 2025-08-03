package com.cibertec.DAWI_T1_FERRE_JHONNY.presentation;

import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.service.CursoService;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.entity.Curso;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.service.MatriculaService;
import com.cibertec.DAWI_T1_FERRE_JHONNY.domain.model.MatriculaModel;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class Init {
    private final CursoService cursoService;
    private final MatriculaService matriculaService;

    @PostConstruct
    public void start(){


        // Probar método
        List<Curso> resultado = cursoService.listCursos("Algo");

        // Mostrar resultados por consola
        System.out.println("Cursos que contienen 'Algo':");
        resultado.forEach(c -> System.out.println(c.getNombre() + " (" + c.getCreditos() + " créditos)"));



        List<MatriculaModel> matriculas = matriculaService.listarMatriculasPorEmail("jhonyff@abc.com");

        // Mostrar resultados por consola
        System.out.println("Matriculas que listan por email");
        matriculas.forEach(m-> System.out.println(m.getNombre_curso()+" "+ m.getEmail()+" "+ m.getNombre()+ " "+m.getCreditos()));

    }
}
