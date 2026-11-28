package br.edu.lab03.matriculas.service;
import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
import br.edu.lab03.matriculas.model.*;import br.edu.lab03.matriculas.repository.*;import java.time.*;import java.util.*;import org.junit.jupiter.api.*;
class PeriodoServiceTest {PeriodoRepository p=mock(PeriodoRepository.class);DisciplinaRepository d=mock(DisciplinaRepository.class);PeriodoService service=new PeriodoService(p,d);PeriodoMatricula periodo=new PeriodoMatricula("p","2026.1",Instant.now(),Instant.now(),false);
 @BeforeEach void setup(){when(p.findById("p")).thenReturn(Optional.of(periodo));when(p.save(any())).thenAnswer(x->x.getArgument(0));}
 @Test void ativaComTresAlunosECancelaComMenos(){var ativa=new Disciplina("1","A","A",4,TipoDisciplina.OBRIGATORIA,"c","pr","2026.1",StatusDisciplina.OFERTADA,3);var cancela=new Disciplina("2","B","B",4,TipoDisciplina.OPTATIVA,"c","pr","2026.1",StatusDisciplina.OFERTADA,2);when(d.findBySemestre("2026.1")).thenReturn(List.of(ativa,cancela));var r=service.encerrar("p");assertTrue(r.encerrado());verify(d).save(ativa.comStatus(StatusDisciplina.ATIVA));verify(d).save(cancela.comStatus(StatusDisciplina.CANCELADA));}
}
