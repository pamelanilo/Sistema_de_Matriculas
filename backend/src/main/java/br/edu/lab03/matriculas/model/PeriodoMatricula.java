package br.edu.lab03.matriculas.model;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
@Document("periodos")
public record PeriodoMatricula(@Id String id, @NotBlank @Indexed(unique=true) String semestre, Instant inicio, Instant fim, boolean encerrado) {
    public boolean aberto(Instant agora) { return !encerrado && !agora.isBefore(inicio) && !agora.isAfter(fim); }
    public PeriodoMatricula encerrar() { return new PeriodoMatricula(id, semestre, inicio, fim, true); }
}

