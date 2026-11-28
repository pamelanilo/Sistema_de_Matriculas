package br.edu.lab03.matriculas.model;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
@Document("disciplinas")
public record Disciplina(@Id String id, @NotBlank @Indexed(unique=true) String codigo, @NotBlank String nome,
    @Min(1) int creditos, TipoDisciplina tipo, String cursoId, String professorId, String semestre,
    StatusDisciplina status, @Min(0) @Max(60) int matriculados) {
    public Disciplina comStatus(StatusDisciplina novo) { return new Disciplina(id,codigo,nome,creditos,tipo,cursoId,professorId,semestre,novo,matriculados); }
}

