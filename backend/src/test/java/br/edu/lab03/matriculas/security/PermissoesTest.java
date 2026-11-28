package br.edu.lab03.matriculas.security;
import static org.junit.jupiter.api.Assertions.*;
import br.edu.lab03.matriculas.controller.*;import org.junit.jupiter.api.Test;import org.springframework.security.access.prepost.PreAuthorize;
class PermissoesTest {
 @Test void controllersExigemOsTresPerfisCorretos(){assertEquals("hasRole('SECRETARIA')",regra(UsuarioController.class));assertEquals("hasRole('ALUNO')",regra(MatriculaController.class));assertEquals("hasRole('PROFESSOR')",regra(ProfessorController.class));}
 private String regra(Class<?> tipo){var a=tipo.getAnnotation(PreAuthorize.class);assertNotNull(a);return a.value();}
}
