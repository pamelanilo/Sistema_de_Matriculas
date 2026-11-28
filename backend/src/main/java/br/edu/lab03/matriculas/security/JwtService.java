package br.edu.lab03.matriculas.security;
import br.edu.lab03.matriculas.model.Usuario;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
@Service
public class JwtService {
 private final SecretKey chave; private final long expiracao;
 public JwtService(@Value("${app.jwt.secret}") String segredo,@Value("${app.jwt.expiration}") long expiracao){this.chave=Keys.hmacShaKeyFor(segredo.getBytes(StandardCharsets.UTF_8));this.expiracao=expiracao;}
 public String gerar(Usuario u){var agora=new Date();return Jwts.builder().subject(u.email()).claim("uid",u.id()).claim("role",u.role().name()).issuedAt(agora).expiration(new Date(agora.getTime()+expiracao)).signWith(chave).compact();}
 public Claims validar(String token){return Jwts.parser().verifyWith(chave).build().parseSignedClaims(token).getPayload();}
}

