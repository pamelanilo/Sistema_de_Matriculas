package br.edu.lab03.matriculas;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@EnableMongoAuditing
@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class)
public class MatriculasApplication {
    private static final Map<String, String> PROPRIEDADES = Map.of(
        "MONGODB_URI", "spring.mongodb.uri",
        "JWT_SECRET", "app.jwt.secret",
        "JWT_EXPIRATION", "app.jwt.expiration",
        "CORS_ALLOWED_ORIGINS", "app.cors-origins",
        "SEED_ENABLED", "app.seed-enabled"
    );

    public static void main(String[] args) {
        carregarDotEnv();
        SpringApplication.run(MatriculasApplication.class, args);
    }

    private static void carregarDotEnv() {
        var arquivo = Path.of(".env");
        if (!Files.isRegularFile(arquivo)) return;
        try {
            for (var linha : Files.readAllLines(arquivo)) {
                var texto = linha.trim();
                if (texto.isEmpty() || texto.startsWith("#") || !texto.contains("=")) continue;
                var partes = texto.split("=", 2);
                var chave = partes[0].trim();
                var valor = partes[1].trim();
                var propriedade = PROPRIEDADES.get(chave);
                if (propriedade != null && System.getProperty(propriedade) == null) {
                    System.setProperty(propriedade, removerAspas(valor));
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível ler o arquivo .env", e);
        }
    }

    private static String removerAspas(String valor) {
        if (valor.length() >= 2 && ((valor.startsWith("\"") && valor.endsWith("\""))
            || (valor.startsWith("'") && valor.endsWith("'")))) {
            return valor.substring(1, valor.length() - 1);
        }
        return valor;
    }
}

