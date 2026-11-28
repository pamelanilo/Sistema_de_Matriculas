package br.edu.lab03.matriculas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("usuarios")
public record Usuario(@Id String id, @NotBlank String nome, @Email @Indexed(unique = true) String email,
                      @JsonIgnore String senha, Role role, String cursoId) {}

