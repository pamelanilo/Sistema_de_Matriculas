package br.edu.lab03.matriculas.repository;
import br.edu.lab03.matriculas.model.*;
import java.util.*;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface UsuarioRepository extends MongoRepository<Usuario,String> {
    Optional<Usuario> findByEmailIgnoreCase(String email);
    List<Usuario> findByRole(Role role);
}

