package br.edu.lab03.matriculas.repository;
import br.edu.lab03.matriculas.model.*;
import java.util.*;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface DisciplinaRepository extends MongoRepository<Disciplina,String> {
    List<Disciplina> findByStatus(StatusDisciplina status);
    List<Disciplina> findByProfessorId(String professorId);
    List<Disciplina> findBySemestre(String semestre);
}

