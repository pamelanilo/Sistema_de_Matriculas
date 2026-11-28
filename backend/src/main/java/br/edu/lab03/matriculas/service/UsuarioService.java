package br.edu.lab03.matriculas.service;
import br.edu.lab03.matriculas.dto.ApiDtos.UsuarioRequest;
import br.edu.lab03.matriculas.exception.RegraNegocioException;
import br.edu.lab03.matriculas.model.*;
import br.edu.lab03.matriculas.repository.UsuarioRepository;
import java.util.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class UsuarioService {
 private final UsuarioRepository repo; private final PasswordEncoder encoder;
 public UsuarioService(UsuarioRepository r,PasswordEncoder e){repo=r;encoder=e;}
 public List<Usuario> listar(Role role){return role==null?repo.findAll():repo.findByRole(role);}
 public Usuario buscar(String id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Usuário não encontrado"));}
 public Usuario criar(UsuarioRequest r){validarSenha(r.senha());return repo.save(new Usuario(null,r.nome(),r.email().toLowerCase(),encoder.encode(r.senha()),r.role(),r.cursoId()));}
 public Usuario atualizar(String id,UsuarioRequest r){var a=buscar(id);if(r.senha()!=null&&!r.senha().isBlank())validarSenha(r.senha());var senha=r.senha()==null||r.senha().isBlank()?a.senha():encoder.encode(r.senha());return repo.save(new Usuario(id,r.nome(),r.email().toLowerCase(),senha,r.role(),r.cursoId()));}
 private void validarSenha(String senha){if(senha==null||senha.length()<8)throw new RegraNegocioException("A senha deve ter ao menos oito caracteres");}
 public void excluir(String id){if(!repo.existsById(id))throw new NoSuchElementException("Usuário não encontrado");repo.deleteById(id);}
}

