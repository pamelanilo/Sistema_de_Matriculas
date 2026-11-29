# 🎓 UniMatrícula — Sistema de Matrículas

> Aplicação web acadêmica para planejar, confirmar e administrar matrículas semestrais, com áreas próprias para secretaria, estudantes e professores.

## 🚧 Status

Implementação funcional para o LAB03. Back-end, front-end, persistência, segurança, testes e pipeline estão incluídos. A execução integrada requer apenas um cluster MongoDB Atlas e as variáveis de ambiente.

## 📝 Sobre e objetivos

O UniMatrícula digitaliza o fluxo semestral de uma universidade. A secretaria administra cadastros e a oferta; o aluno escolhe disciplinas dentro das regras; o professor consulta turmas. O objetivo é manter as regras críticas no servidor, garantir acesso por perfil e proteger vagas mesmo sob requisições concorrentes.

## ✨ Funcionalidades principais

- Login JWT, senha BCrypt e rotas protegidas por `SECRETARIA`, `ALUNO` e `PROFESSOR`.
- Secretaria: indicadores, pessoas, cursos/créditos, disciplinas/currículo, períodos e encerramento.
- Aluno: oferta com vagas, seleção em lote, confirmação, cancelamento e status.
- Professor: disciplinas atribuídas e relação de alunos confirmados.
- Limites de 4 obrigatórias, 2 optativas, 60 vagas e prevenção de duplicidade.
- Encerramento que ativa turmas com 3 ou mais alunos e cancela as demais.
- Porta de cobrança com implementação simulada substituível.
- Interface responsiva em português, com feedback, carregamento, vazios e confirmação destrutiva.

## Requisitos

### Funcionais

| ID | Requisito |
|---|---|
| RF01 | Autenticar usuários e aplicar permissões por perfil. |
| RF02 | Manter alunos, professores, cursos e disciplinas. |
| RF03 | Configurar e encerrar períodos de matrícula. |
| RF04 | Confirmar/cancelar matrículas respeitando período, tipo e vagas. |
| RF05 | Ativar ou cancelar disciplinas ao encerrar o período. |
| RF06 | Permitir ao professor consultar suas turmas e alunos. |
| RF07 | Notificar a cobrança depois da confirmação. |

### Não funcionais

| ID | Requisito |
|---|---|
| RNF01 | API Java 25/Spring Boot 4 e SPA React/Vite. |
| RNF02 | Dados no MongoDB Atlas; segredos somente no ambiente. |
| RNF03 | JWT assinado, BCrypt e autorização no servidor. |
| RNF04 | Interface responsiva e acessível, em pt-BR. |
| RNF05 | Operação de matrícula transacional e contador de vagas atualizado condicionalmente. |

## Histórias e critérios de aceitação

| História | Critérios de aceitação |
|---|---|
| Como aluno, quero escolher disciplinas. | Somente período aberto; até 4 obrigatórias e 2 optativas; sem repetição; turma ofertada e abaixo de 60. |
| Como aluno, quero cancelar uma matrícula. | Apenas o próprio aluno, durante o período e uma única vez; a vaga é devolvida. |
| Como secretaria, quero encerrar o período. | Turmas com ≥3 ficam `ATIVA`; turmas com <3 ficam `CANCELADA`; período fica encerrado. |
| Como professor, quero ver minha turma. | Apenas disciplinas atribuídas ao usuário autenticado e somente alunos confirmados. |
| Como instituição, quero iniciar a cobrança. | Uma notificação é emitida após a confirmação transacional da seleção. |

### Disciplinas alternativas

O enunciado não define prioridade, equivalência ou substituição automática. Por isso, alternativas são tratadas como optativas normais e **não são realocadas automaticamente**. A seleção é confirmada integralmente ou rejeitada: se uma escolha estiver lotada, o aluno recebe erro e pode escolher outra. Essa decisão evita uma matrícula não consentida e deixa futura equivalência curricular isolada em um novo serviço.

## 🛠 Tecnologias

- Back-end: Java 25, Spring Boot 4.0.1, Spring Security, Spring Data MongoDB, Bean Validation, JJWT e springdoc.
- Front-end: React, Vite, CSS responsivo e Lucide Icons.
- Dados: MongoDB Atlas com índices únicos e transações.
- Qualidade: JUnit 5, Mockito, ESLint e GitHub Actions.

## Arquitetura

Monólito em camadas: controllers recebem DTOs; services concentram casos de uso e transações; repositories isolam MongoDB; security valida JWT; gateways isolam integrações externas. Diagramas editáveis estão em [`docs/diagramas.md`](docs/diagramas.md), documentação de API em [`docs/api.md`](docs/api.md).

```text
frontend React ──HTTPS/JSON──> controllers ──> services ──> repositories ──> MongoDB Atlas
                                             └──────────> CobrancaGateway (simulado)
```

O índice composto único `(alunoId, disciplinaId)` bloqueia duplicidade. A atualização condicional `matriculados < 60`, dentro de transação MongoDB, impede que concorrência ultrapasse a capacidade. O Atlas deve usar replica set (padrão dos clusters Atlas) para transações.

## 🔧 Instalação e execução

### Pré-requisitos

- JDK 25, Maven 3.9+, Node.js 20+ e conta MongoDB Atlas.

### MongoDB Atlas

1. Crie um cluster (M0 serve para demonstração), um usuário de banco e libere seu IP em *Network Access*.
2. Copie `backend/.env.example` para `backend/.env` e troque `MONGODB_URI` pela conexão do seu cluster, incluindo `/matriculas` antes dos parâmetros.
3. Defina `JWT_SECRET` com no mínimo 32 caracteres aleatórios. Não versione `.env`.
4. O back-end lê `backend/.env` no desenvolvimento e também aceita variáveis do processo em produção. O Vite usa `frontend/.env` com `VITE_API_URL`.

| Variável | Uso |
|---|---|
| `MONGODB_URI` | Conexão Atlas e nome do banco. |
| `JWT_SECRET` | Assinatura HMAC do token (mín. 32 caracteres). |
| `JWT_EXPIRATION` | Validade em milissegundos. |
| `CORS_ALLOWED_ORIGINS` | Origens do front-end separadas por vírgula. |
| `VITE_API_URL` | Base pública da API, terminando em `/api`. |
| `SEED_ENABLED` | `true` cria a demonstração somente se não houver usuários. |

### Executar

```powershell
# terminal 1
cd backend
mvn spring-boot:run

# terminal 2
cd frontend
Copy-Item .env.example .env
npm ci
npm run dev
```

Acesse `http://localhost:5173`. Swagger: `http://localhost:8080/swagger-ui.html`.

Um roteiro completo, incluindo criação do usuário no Atlas, liberação de IP, solução de erros e validação dos três perfis, está em [`docs/GUIA_EXECUCAO.md`](docs/GUIA_EXECUCAO.md).

### Credenciais fictícias

Com `SEED_ENABLED=true`, todos usam a senha `Demo@123`:

| Perfil | E-mail |
|---|---|
| Secretaria | `secretaria@demo.edu` |
| Aluno | `aluno@demo.edu` |
| Professor | `professor@demo.edu` |

Desative a carga após o primeiro início. Nenhum dado pessoal real é incluído.

### Substituir a cobrança simulada

Implemente `CobrancaGateway`, registre a classe como bean Spring e remova/desabilite `CobrancaSimuladaGateway`. Para produção, recomenda-se persistir um evento/outbox na mesma transação e publicá-lo de forma assíncrona, evitando que indisponibilidade externa desfaça a matrícula.

## API

Principais bases: `/api/auth`, `/api/usuarios`, `/api/cursos`, `/api/disciplinas`, `/api/periodos`, `/api/matriculas` e `/api/professor`. Consulte a tabela completa em [`docs/api.md`](docs/api.md) ou o OpenAPI gerado.

## Testes

```powershell
cd backend; mvn test
cd ../frontend; npm ci; npm run lint; npm run build
```

Os testes cobrem autenticação válida/inválida, duplicidade, período encerrado, falta de vagas, limites obrigatórios/optativos, cancelamento, cobrança e limiar de ativação. O filtro de segurança e `@PreAuthorize` protegem os três perfis; o pipeline repete build, testes e lint a cada push/PR.

## Matriz de rastreabilidade

| Requisito | Implementação | Teste |
|---|---|---|
| RF01/RNF03 | `security/`, `AuthService` | `AuthServiceTest` |
| RF02 | `AcademicoController`, `UsuarioService` e CRUDs React | validação no build/API e fluxo manual |
| RF03/RF05 | `PeriodoService` | `PeriodoServiceTest` |
| RF04/RNF05 | `MatriculaService`, índices MongoDB | `MatriculaServiceTest` |
| RF06 | `ProfessorController` | autorização e consulta filtrada |
| RF07 | `CobrancaGateway` | `confirmaENotificaCobranca` |

## Estrutura

```text
backend/                 API Spring Boot e testes
frontend/                SPA React/Vite
docs/                    API e diagramas editáveis
.github/workflows/       integração contínua
.env.example             contrato de configuração
```

## Limitações conhecidas

- Não há recuperação de senha, envio real de cobrança ou deploy, pois dependem de serviços/credenciais externos.
- A integração de cobrança é simulada por contrato, pois o laboratório não fornece um serviço externo.
- A criação do primeiro usuário depende da carga opcional; em produção, faça bootstrap controlado e desative-a.

## Autoria e licença

Projeto acadêmico. O repositório não informa integrantes ou licença; esses campos devem ser preenchidos pelos responsáveis reais.
