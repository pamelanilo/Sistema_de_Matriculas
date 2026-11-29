# Diagramas editáveis

## Casos de uso

```mermaid
flowchart LR
  S[Secretaria] --> G[Gerenciar pessoas, cursos e disciplinas]
  S --> P[Configurar e encerrar período]
  A[Aluno] --> L[Autenticar]
  A --> M[Confirmar ou cancelar matrícula]
  R[Professor] --> T[Consultar disciplinas e turmas]
  M --> C[Notificar cobrança]
```

## Classes

```mermaid
classDiagram
  Usuario --> Curso : aluno pertence
  Disciplina --> Curso
  Disciplina --> Usuario : professor
  Matricula --> Usuario : aluno
  Matricula --> Disciplina
  PeriodoMatricula "1" --> "*" Disciplina : semestre
  class Usuario { id; nome; email; senha; role; cursoId }
  class Curso { id; codigo; nome; creditosObrigatorios; creditosOptativos }
  class Disciplina { id; codigo; nome; tipo; cursoId; professorId; semestre; status; matriculados }
  class Matricula { id; alunoId; disciplinaId; semestre; status; criadaEm }
  class PeriodoMatricula { id; semestre; inicio; fim; encerrado }
```

Cada oferta é identificada de forma única pelo par `codigo + semestre`. Assim, uma mesma disciplina pode ser ofertada novamente sem sobrescrever o histórico anterior.


## Arquitetura

```mermaid
flowchart LR
  UI[React + Vite] -->|JWT/JSON| CT[Controllers]
  CT --> SV[Services]
  SV --> RP[Repositories]
  RP --> DB[(MongoDB Atlas)]
  SV --> GW[CobrancaGateway]
  GW --> SIM[Simulador/Log]
```

## Sequência — login

```mermaid
sequenceDiagram
  participant U as Usuário
  participant F as React
  participant A as AuthService
  participant D as MongoDB
  U->>F: e-mail e senha
  F->>A: POST /auth/login
  A->>D: buscar por e-mail
  A->>A: validar BCrypt e gerar JWT
  A-->>F: token e perfil
```

## Sequência — confirmação

```mermaid
sequenceDiagram
  participant A as Aluno
  participant S as MatriculaService
  participant D as MongoDB
  participant C as CobrancaGateway
  A->>S: confirmar seleção
  S->>D: validar período, limites e duplicidade
  loop cada disciplina
    S->>D: incremento se matriculados < 60
    S->>D: inserir matrícula
  end
  S->>C: notificar confirmação
  S-->>A: matrículas confirmadas
```

## Sequência — encerramento

```mermaid
sequenceDiagram
  participant S as Secretaria
  participant P as PeriodoService
  participant D as MongoDB
  S->>P: encerrar período
  P->>D: listar disciplinas do semestre
  P->>D: ATIVA se >= 3; CANCELADA se < 3
  P->>D: marcar período encerrado
  P-->>S: período encerrado
```

