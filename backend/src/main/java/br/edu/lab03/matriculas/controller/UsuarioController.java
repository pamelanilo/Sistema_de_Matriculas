package br.edu.lab03.matriculas.controller;
import br.edu.lab03.matriculas.dto.ApiDtos.UsuarioRequest; import br.edu.lab03.matriculas.model.*; import br.edu.lab03.matriculas.service.UsuarioService; import jakarta.validation.Valid; import java.util.List;
import org.springframework.http.*; import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/usuarios") @PreAuthorize("hasRole('SECRETARIA')")
public class UsuarioController { private final UsuarioService s; public UsuarioController(UsuarioService s){this.s=s;} @GetMapping public List<Usuario> listar(@RequestParam(required=false) Role role){return s.listar(role);}@GetMapping("/{id}") public Usuario buscar(@PathVariable String id){return s.buscar(id);}@PostMapping @ResponseStatus(HttpStatus.CREATED) public Usuario criar(@Valid @RequestBody UsuarioRequest r){return s.criar(r);}@PutMapping("/{id}") public Usuario editar(@PathVariable String id,@Valid @RequestBody UsuarioRequest r){return s.atualizar(id,r);}@DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable String id){s.excluir(id);} }

