package br.edu.lab03.matriculas.controller;
import br.edu.lab03.matriculas.dto.ApiDtos.ConfirmacaoRequest; import br.edu.lab03.matriculas.model.Matricula; import br.edu.lab03.matriculas.service.MatriculaService; import jakarta.validation.Valid; import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/matriculas") @PreAuthorize("hasRole('ALUNO')")
public class MatriculaController {private final MatriculaService s;public MatriculaController(MatriculaService s){this.s=s;}private String id(Authentication a){return (String)a.getDetails();}@GetMapping public List<Matricula> minhas(Authentication a){return s.doAluno(id(a));}@PostMapping("/confirmar") public List<Matricula> confirmar(Authentication a,@Valid @RequestBody ConfirmacaoRequest r){return s.confirmar(id(a),r.disciplinas());}@DeleteMapping("/{matriculaId}") public Matricula cancelar(Authentication a,@PathVariable String matriculaId){return s.cancelar(id(a),matriculaId);} }

