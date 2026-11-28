package br.edu.lab03.matriculas.service;
import br.edu.lab03.matriculas.model.*; import br.edu.lab03.matriculas.repository.*; import java.util.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service
public class PeriodoService {
 private final PeriodoRepository periodos; private final DisciplinaRepository disciplinas;
 public PeriodoService(PeriodoRepository p,DisciplinaRepository d){periodos=p;disciplinas=d;}
 @Transactional public PeriodoMatricula encerrar(String id){var p=periodos.findById(id).orElseThrow(()->new NoSuchElementException("Período não encontrado"));for(var d:disciplinas.findBySemestre(p.semestre()))if(d.status()==StatusDisciplina.OFERTADA)disciplinas.save(d.comStatus(d.matriculados()>=3?StatusDisciplina.ATIVA:StatusDisciplina.CANCELADA));return periodos.save(p.encerrar());}
}
