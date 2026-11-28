package br.edu.lab03.matriculas.repository;
import br.edu.lab03.matriculas.model.Curso;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface CursoRepository extends MongoRepository<Curso,String> {}

