package br.edu.lab03.matriculas.service;
import br.edu.lab03.matriculas.dto.ApiDtos.*;
import br.edu.lab03.matriculas.exception.RegraNegocioException;
import br.edu.lab03.matriculas.repository.UsuarioRepository;
import br.edu.lab03.matriculas.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UsuarioRepository usuarios; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthService(UsuarioRepository u,PasswordEncoder e,JwtService j){usuarios=u;encoder=e;jwt=j;}
 public LoginResponse login(LoginRequest r){var u=usuarios.findByEmailIgnoreCase(r.email()).filter(x->encoder.matches(r.senha(),x.senha())).orElseThrow(()->new RegraNegocioException("E-mail ou senha inválidos"));return new LoginResponse(jwt.gerar(u),u.nome(),u.email(),u.role());}
}

