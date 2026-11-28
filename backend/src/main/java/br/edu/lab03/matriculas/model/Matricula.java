package br.edu.lab03.matriculas.model;
import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;
@Document("matriculas")
@CompoundIndex(name="aluno_disciplina_unica", def="{'alunoId':1,'disciplinaId':1}", unique=true)
public record Matricula(@Id String id, String alunoId, String disciplinaId, String semestre,
                        StatusMatricula status, Instant criadaEm, Instant canceladaEm) {
    public Matricula cancelar(Instant agora) { return new Matricula(id,alunoId,disciplinaId,semestre,StatusMatricula.CANCELADA,criadaEm,agora); }
}
