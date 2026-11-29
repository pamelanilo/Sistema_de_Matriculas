package br.edu.lab03.matriculas.service;
import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
import br.edu.lab03.matriculas.dto.ApiDtos.LoginRequest;import br.edu.lab03.matriculas.exception.AutenticacaoException;import br.edu.lab03.matriculas.model.*;import br.edu.lab03.matriculas.repository.UsuarioRepository;import br.edu.lab03.matriculas.security.JwtService;import java.util.Optional;
import org.junit.jupiter.api.*;import org.springframework.security.crypto.password.PasswordEncoder;
class AuthServiceTest {UsuarioRepository repo=mock(UsuarioRepository.class);PasswordEncoder encoder=mock(PasswordEncoder.class);JwtService jwt=mock(JwtService.class);AuthService service=new AuthService(repo,encoder,jwt);Usuario user=new Usuario("1","Aluno","aluno@demo.edu","hash",Role.ALUNO,null);
 @Test void autenticaCredenciaisValidas(){when(repo.findByEmailIgnoreCase(user.email())).thenReturn(Optional.of(user));when(encoder.matches("senha","hash")).thenReturn(true);when(jwt.gerar(user)).thenReturn("token");var r=service.login(new LoginRequest(user.email(),"senha"));assertEquals("token",r.token());assertEquals(Role.ALUNO,r.perfil());}
 @Test void rejeitaSenhaInvalida(){when(repo.findByEmailIgnoreCase(user.email())).thenReturn(Optional.of(user));assertThrows(AutenticacaoException.class,()->service.login(new LoginRequest(user.email(),"errada")));}
}

