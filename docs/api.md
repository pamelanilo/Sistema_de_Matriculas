# API REST

Todas as rotas, exceto login e OpenAPI, exigem `Authorization: Bearer <token>`. Corpos e respostas são JSON. Erros usam `{ instante, status, mensagem, detalhes }`.

| Método | Rota | Perfil | Finalidade |
|---|---|---|---|
| POST | `/api/auth/login` | Público | Autenticar. |
| GET/POST | `/api/usuarios` | Secretaria | Listar/criar pessoas. |
| GET/PUT/DELETE | `/api/usuarios/{id}` | Secretaria | Consultar/editar/excluir pessoa. |
| GET | `/api/cursos` | Autenticado | Listar cursos. |
| POST/PUT/DELETE | `/api/cursos[/{id}]` | Secretaria | Manter cursos. |
| GET | `/api/disciplinas?status=OFERTADA` | Autenticado | Consultar currículo/oferta e vagas. |
| POST/PUT/DELETE | `/api/disciplinas[/{id}]` | Secretaria | Manter disciplinas. |
| GET/POST/PUT | `/api/periodos[/{id}]` | Secretaria | Manter períodos. |
| POST | `/api/periodos/{id}/encerrar` | Secretaria | Processar turmas e encerrar. |
| GET | `/api/matriculas` | Aluno | Consultar matrículas próprias. |
| POST | `/api/matriculas/confirmar` | Aluno | Confirmar seleção: `{ "disciplinas": ["id"] }`. |
| DELETE | `/api/matriculas/{id}` | Aluno | Cancelar matrícula própria. |
| GET | `/api/professor/disciplinas` | Professor | Consultar atribuições. |
| GET | `/api/professor/disciplinas/{id}/alunos` | Professor | Consultar turma própria. |
| GET | `/api/dashboard` | Secretaria | Indicadores administrativos. |

O contrato OpenAPI vivo fica em `/v3/api-docs`; a interface Swagger, em `/swagger-ui.html`.

