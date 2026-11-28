package br.edu.lab03.matriculas.repository;
import br.edu.lab03.matriculas.model.*;
import java.util.*;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface MatriculaRepository extends MongoRepository<Matricula,String> {
    boolean existsByAlunoIdAndDisciplinaId(String alunoId,String disciplinaId);
    List<Matricula> findByAlunoId(String alunoId);
    List<Matricula> findByDisciplinaIdAndStatus(String disciplinaId,StatusMatricula status);
    long countByAlunoIdAndSemestreAndStatus(String alunoId,String semestre,StatusMatricula status);
}

