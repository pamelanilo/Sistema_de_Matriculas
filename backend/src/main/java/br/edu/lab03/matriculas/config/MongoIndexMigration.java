package br.edu.lab03.matriculas.config;

import br.edu.lab03.matriculas.model.Disciplina;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;

@Component
@Order(0)
public class MongoIndexMigration implements CommandLineRunner {
    private final MongoTemplate mongo;

    public MongoIndexMigration(MongoTemplate mongo) {
        this.mongo = mongo;
    }

    @Override
    public void run(String... args) {
        var indices = mongo.indexOps(Disciplina.class);
        indices.getIndexInfo().stream()
            .filter(indice -> "codigo".equals(indice.getName()))
            .findFirst()
            .ifPresent(indice -> indices.dropIndex("codigo"));
    }
}
