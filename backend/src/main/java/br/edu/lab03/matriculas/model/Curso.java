package br.edu.lab03.matriculas.model;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
@Document("cursos")
public record Curso(@Id String id, @NotBlank @Indexed(unique=true) String codigo, @NotBlank String nome,
                    @Min(1) int creditosObrigatorios, @Min(0) int creditosOptativos) {}

