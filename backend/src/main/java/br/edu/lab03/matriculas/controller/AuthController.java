package br.edu.lab03.matriculas.controller;
import br.edu.lab03.matriculas.dto.ApiDtos.*; import br.edu.lab03.matriculas.service.AuthService; import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth")
public class AuthController { private final AuthService service; public AuthController(AuthService s){service=s;} @PostMapping("/login") public LoginResponse login(@Valid @RequestBody LoginRequest r){return service.login(r);} }

