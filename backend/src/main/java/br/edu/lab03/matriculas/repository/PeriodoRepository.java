package br.edu.lab03.matriculas.repository;
import br.edu.lab03.matriculas.model.PeriodoMatricula;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface PeriodoRepository extends MongoRepository<PeriodoMatricula,String> { Optional<PeriodoMatricula> findBySemestre(String semestre); }

