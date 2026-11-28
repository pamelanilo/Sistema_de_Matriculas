package br.edu.lab03.matriculas.security;
import jakarta.servlet.*; import jakarta.servlet.http.*; import java.io.IOException; import java.util.List;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
@Component
public class JwtFilter extends OncePerRequestFilter {
 private final JwtService jwt; public JwtFilter(JwtService jwt){this.jwt=jwt;}
 @Override protected void doFilterInternal(HttpServletRequest r,HttpServletResponse s,FilterChain c)throws ServletException,IOException{
  var h=r.getHeader("Authorization");
  if(h!=null&&h.startsWith("Bearer ")) try {var p=jwt.validar(h.substring(7));var a=new SimpleGrantedAuthority("ROLE_"+p.get("role",String.class));var auth=new UsernamePasswordAuthenticationToken(p.getSubject(),null,List.of(a));auth.setDetails(p.get("uid",String.class));SecurityContextHolder.getContext().setAuthentication(auth);} catch(Exception ignored){SecurityContextHolder.clearContext();}
  c.doFilter(r,s);
 }
}

