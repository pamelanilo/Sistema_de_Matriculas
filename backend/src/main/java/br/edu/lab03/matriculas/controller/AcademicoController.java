package br.edu.lab03.matriculas.controller;
import br.edu.lab03.matriculas.model.*; import br.edu.lab03.matriculas.repository.*; import jakarta.validation.Valid; import java.util.*;
import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api")
public class AcademicoController {
 private final CursoRepository cursos; private final DisciplinaRepository disciplinas;
 public AcademicoController(CursoRepository c,DisciplinaRepository d){cursos=c;disciplinas=d;}
 @GetMapping("/cursos") public List<Curso> cursos(){return cursos.findAll();}
 @PostMapping("/cursos") @PreAuthorize("hasRole('SECRETARIA')") @ResponseStatus(HttpStatus.CREATED) public Curso criarCurso(@Valid @RequestBody Curso c){return cursos.save(c);}
 @PutMapping("/cursos/{id}") @PreAuthorize("hasRole('SECRETARIA')") public Curso editarCurso(@PathVariable String id,@Valid @RequestBody Curso c){if(!cursos.existsById(id))throw new NoSuchElementException("Curso não encontrado");return cursos.save(new Curso(id,c.codigo(),c.nome(),c.creditosObrigatorios(),c.creditosOptativos()));}
 @DeleteMapping("/cursos/{id}") @PreAuthorize("hasRole('SECRETARIA')") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluirCurso(@PathVariable String id){cursos.deleteById(id);}
 @GetMapping("/disciplinas") public List<Disciplina> disciplinas(@RequestParam(required=false) StatusDisciplina status){return status==null?disciplinas.findAll():disciplinas.findByStatus(status);}
 @PostMapping("/disciplinas") @PreAuthorize("hasRole('SECRETARIA')") @ResponseStatus(HttpStatus.CREATED) public Disciplina criarDisciplina(@Valid @RequestBody Disciplina d){return disciplinas.save(d);}
 @PutMapping("/disciplinas/{id}") @PreAuthorize("hasRole('SECRETARIA')") public Disciplina editarDisciplina(@PathVariable String id,@Valid @RequestBody Disciplina d){if(!disciplinas.existsById(id))throw new NoSuchElementException("Disciplina não encontrada");return disciplinas.save(new Disciplina(id,d.codigo(),d.nome(),d.creditos(),d.tipo(),d.cursoId(),d.professorId(),d.semestre(),d.status(),d.matriculados()));}
 @DeleteMapping("/disciplinas/{id}") @PreAuthorize("hasRole('SECRETARIA')") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluirDisciplina(@PathVariable String id){disciplinas.deleteById(id);}
}

