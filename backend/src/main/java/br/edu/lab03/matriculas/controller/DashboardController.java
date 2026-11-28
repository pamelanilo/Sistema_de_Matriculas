package br.edu.lab03.matriculas.controller;
import br.edu.lab03.matriculas.model.*;import br.edu.lab03.matriculas.repository.*;import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/dashboard") @PreAuthorize("hasRole('SECRETARIA')")
public class DashboardController {private final UsuarioRepository u;private final CursoRepository c;private final DisciplinaRepository d;private final MatriculaRepository m;public DashboardController(UsuarioRepository u,CursoRepository c,DisciplinaRepository d,MatriculaRepository m){this.u=u;this.c=c;this.d=d;this.m=m;}@GetMapping public Map<String,Long> dados(){return Map.of("alunos",(long)u.findByRole(Role.ALUNO).size(),"professores",(long)u.findByRole(Role.PROFESSOR).size(),"cursos",c.count(),"disciplinas",d.count(),"matriculas",m.count());}}

