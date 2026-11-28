package br.edu.lab03.matriculas.service;
import java.util.List;
import org.slf4j.*;
import org.springframework.stereotype.Component;
@Component
public class CobrancaSimuladaGateway implements CobrancaGateway {
 private static final Logger LOG=LoggerFactory.getLogger(CobrancaSimuladaGateway.class);
 @Override public void notificarConfirmacao(String alunoId,String semestre,List<String> disciplinas){LOG.info("COBRANCA_SIMULADA aluno={} semestre={} disciplinas={}",alunoId,semestre,disciplinas);}
}

