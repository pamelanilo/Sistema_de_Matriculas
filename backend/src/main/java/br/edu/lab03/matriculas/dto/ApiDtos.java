package br.edu.lab03.matriculas.dto;
import br.edu.lab03.matriculas.model.Role;
import jakarta.validation.constraints.*;
import java.time.Instant;
import java.util.List;
public final class ApiDtos {
    private ApiDtos() {}
    public record LoginRequest(@NotBlank @Email String email,@NotBlank String senha) {}
    public record LoginResponse(String token,String nome,String email,Role perfil) {}
    public record UsuarioRequest(@NotBlank String nome,@NotBlank @Email String email,String senha,Role role,String cursoId) {}
    public record MatriculaRequest(@NotBlank String disciplinaId) {}
    public record ConfirmacaoRequest(@NotEmpty List<String> disciplinas) {}
    public record Erro(Instant instante,int status,String mensagem,List<String> detalhes) {}
}

