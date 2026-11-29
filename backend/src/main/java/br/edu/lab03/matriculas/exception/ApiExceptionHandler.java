package br.edu.lab03.matriculas.exception;
import br.edu.lab03.matriculas.dto.ApiDtos.Erro;
import java.time.Instant;
import java.util.*;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(AutenticacaoException.class) ResponseEntity<Erro> autenticacao(AutenticacaoException e){return resposta(HttpStatus.UNAUTHORIZED,e.getMessage(),List.of());}
 @ExceptionHandler(RegraNegocioException.class) ResponseEntity<Erro> regra(RegraNegocioException e){return resposta(HttpStatus.UNPROCESSABLE_ENTITY,e.getMessage(),List.of());}
 @ExceptionHandler(DuplicateKeyException.class) ResponseEntity<Erro> duplicado(){return resposta(HttpStatus.CONFLICT,"Registro duplicado",List.of());}
 @ExceptionHandler(NoSuchElementException.class) ResponseEntity<Erro> naoEncontrado(NoSuchElementException e){return resposta(HttpStatus.NOT_FOUND,e.getMessage(),List.of());}
 @ExceptionHandler(AccessDeniedException.class) ResponseEntity<Erro> negado(){return resposta(HttpStatus.FORBIDDEN,"Acesso negado",List.of());}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<Erro> validacao(MethodArgumentNotValidException e){var d=e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).toList(); return resposta(HttpStatus.BAD_REQUEST,"Dados inválidos",d);}
 private ResponseEntity<Erro> resposta(HttpStatus s,String m,List<String>d){return ResponseEntity.status(s).body(new Erro(Instant.now(),s.value(),m,d));}
}

