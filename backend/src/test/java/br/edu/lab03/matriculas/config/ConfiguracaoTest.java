package br.edu.lab03.matriculas.config;

import static org.junit.jupiter.api.Assertions.*;

import br.edu.lab03.matriculas.model.Disciplina;
import org.junit.jupiter.api.Test;
import org.springframework.data.mongodb.core.index.CompoundIndex;

class ConfiguracaoTest {
    @Test
    void corsAutorizaAOrigemDoFrontend() {
        var fonte = new SecurityConfig().cors("http://localhost:5173");
        var configuracao = fonte.getCorsConfigurations().get("/**");
        assertNotNull(configuracao);
        assertEquals("http://localhost:5173", configuracao.checkOrigin("http://localhost:5173"));
        assertNull(configuracao.checkOrigin("https://origem-nao-autorizada.example"));
    }

    @Test
    void disciplinaEhUnicaPorCodigoESemestre() {
        var indice = Disciplina.class.getAnnotation(CompoundIndex.class);
        assertNotNull(indice);
        assertTrue(indice.unique());
        assertTrue(indice.def().contains("codigo"));
        assertTrue(indice.def().contains("semestre"));
    }
}
