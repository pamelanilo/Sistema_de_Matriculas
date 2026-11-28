package br.edu.lab03.matriculas.service;
import br.edu.lab03.matriculas.exception.RegraNegocioException;
import br.edu.lab03.matriculas.model.*;
import br.edu.lab03.matriculas.repository.*;
import java.time.*; import java.util.*;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class MatriculaService {
 private final MatriculaRepository matriculas; private final DisciplinaRepository disciplinas; private final PeriodoRepository periodos; private final MongoTemplate mongo; private final CobrancaGateway cobranca;
 public MatriculaService(MatriculaRepository m,DisciplinaRepository d,PeriodoRepository p,MongoTemplate mongo,CobrancaGateway c){matriculas=m;disciplinas=d;periodos=p;this.mongo=mongo;cobranca=c;}
 public List<Matricula> doAluno(String alunoId){return matriculas.findByAlunoId(alunoId);}
 @Transactional public List<Matricula> confirmar(String alunoId,List<String> ids){
  if(ids==null||ids.isEmpty())throw new RegraNegocioException("Selecione ao menos uma disciplina");
  if(ids.size()!=new HashSet<>(ids).size())throw new RegraNegocioException("Há disciplinas repetidas na seleção");
  var ds=ids.stream().map(id->disciplinas.findById(id).orElseThrow(()->new NoSuchElementException("Disciplina não encontrada"))).toList();
  var semestre=ds.getFirst().semestre(); if(ds.stream().anyMatch(d->!Objects.equals(semestre,d.semestre())))throw new RegraNegocioException("Todas as disciplinas devem pertencer ao mesmo semestre");
  var periodo=periodos.findBySemestre(semestre).orElseThrow(()->new RegraNegocioException("Período de matrícula não configurado")); if(!periodo.aberto(Instant.now()))throw new RegraNegocioException("Matrículas fora do período permitido");
  if(ds.stream().anyMatch(d->d.status()!=StatusDisciplina.OFERTADA))throw new RegraNegocioException("Uma disciplina selecionada não está disponível");
  if(ids.stream().anyMatch(id->matriculas.existsByAlunoIdAndDisciplinaId(alunoId,id)))throw new RegraNegocioException("Matrícula duplicada");
  var atuais=matriculas.findByAlunoId(alunoId).stream().filter(m->m.status()==StatusMatricula.CONFIRMADA&&m.semestre().equals(semestre)).map(m->disciplinas.findById(m.disciplinaId()).orElse(null)).filter(Objects::nonNull).toList();
  long obrig=atuais.stream().filter(d->d.tipo()==TipoDisciplina.OBRIGATORIA).count()+ds.stream().filter(d->d.tipo()==TipoDisciplina.OBRIGATORIA).count();
  long opt=atuais.stream().filter(d->d.tipo()==TipoDisciplina.OPTATIVA).count()+ds.stream().filter(d->d.tipo()==TipoDisciplina.OPTATIVA).count();
  if(obrig>4)throw new RegraNegocioException("Limite de quatro disciplinas obrigatórias excedido"); if(opt>2)throw new RegraNegocioException("Limite de duas disciplinas optativas excedido");
  var agora=Instant.now(); var salvas=new ArrayList<Matricula>();
  for(var d:ds){var q=Query.query(Criteria.where("_id").is(d.id()).and("matriculados").lt(60).and("status").is(StatusDisciplina.OFERTADA));var atualizada=mongo.findAndModify(q,new Update().inc("matriculados",1),Disciplina.class);if(atualizada==null)throw new RegraNegocioException("Não há vagas em "+d.nome());salvas.add(matriculas.save(new Matricula(null,alunoId,d.id(),semestre,StatusMatricula.CONFIRMADA,agora,null)));}
  cobranca.notificarConfirmacao(alunoId,semestre,ids); return salvas;
 }
 @Transactional public Matricula cancelar(String alunoId,String matriculaId){var m=matriculas.findById(matriculaId).orElseThrow(()->new NoSuchElementException("Matrícula não encontrada"));if(!m.alunoId().equals(alunoId))throw new RegraNegocioException("Matrícula não pertence ao aluno");if(m.status()==StatusMatricula.CANCELADA)throw new RegraNegocioException("Matrícula já cancelada");var p=periodos.findBySemestre(m.semestre()).orElseThrow(()->new RegraNegocioException("Período não configurado"));if(!p.aberto(Instant.now()))throw new RegraNegocioException("Cancelamento fora do período permitido");mongo.updateFirst(Query.query(Criteria.where("_id").is(m.disciplinaId()).and("matriculados").gt(0)),new Update().inc("matriculados",-1),Disciplina.class);return matriculas.save(m.cancelar(Instant.now()));}
}

