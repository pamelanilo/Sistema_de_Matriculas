# Guia de execução em outra máquina

Este roteiro permite avaliar o projeto sem reutilizar credenciais dos autores. Nunca versione os arquivos `.env`.

## 1. Pré-requisitos

- Git;
- JDK 25 (`java -version`);
- Maven 3.9 ou superior (`mvn -version`);
- Node.js 20 ou superior (`node --version`);
- uma conta gratuita no MongoDB Atlas.

## 2. Preparar o MongoDB Atlas

1. No Atlas, crie ou abra um cluster gratuito.
2. Em **Security → Database & Network Access → Database Users**, crie um usuário por senha com permissão de leitura e escrita.
3. Em **Network Access**, adicione o IP da máquina avaliadora.
4. Em **Database → Clusters → Connect → Drivers**, selecione Java e copie a URL `mongodb+srv://...`.
5. Acrescente `/matriculas` antes de `?` e, se necessário, `authSource=admin` aos parâmetros.

Exemplo sem credenciais reais:

```text
mongodb+srv://usuario:senha@cluster.exemplo.mongodb.net/matriculas?retryWrites=true&w=majority&authSource=admin
```

Caracteres especiais da senha devem ser codificados para URL. No PowerShell:

```powershell
[uri]::EscapeDataString('senha-original')
```

## 3. Configurar o back-end

Na raiz clonada:

```powershell
Copy-Item backend/.env.example backend/.env
```

Edite `backend/.env`:

```properties
MONGODB_URI=mongodb+srv://usuario:senha@cluster.exemplo.mongodb.net/matriculas?retryWrites=true&w=majority&authSource=admin
JWT_SECRET=uma-chave-aleatoria-com-no-minimo-32-caracteres
JWT_EXPIRATION=86400000
CORS_ALLOWED_ORIGINS=http://localhost:5173
SEED_ENABLED=true
```

Uma chave JWT pode ser criada no PowerShell com:

```powershell
([guid]::NewGuid().ToString('N') + [guid]::NewGuid().ToString('N'))
```

Inicie a API:

```powershell
cd backend
mvn spring-boot:run
```

O resultado esperado contém `Tomcat started on port 8080` e `Started MatriculasApplication`.

## 4. Configurar o front-end

Em outro terminal:

```powershell
cd frontend
Copy-Item .env.example .env
npm ci
npm run dev
```

Acesse `http://localhost:5173`.

## 5. Usuários demonstrativos

São criados somente quando `SEED_ENABLED=true` e ainda não existem usuários:

| Perfil | E-mail | Senha |
|---|---|---|
| Secretaria | `secretaria@demo.edu` | `Demo@123` |
| Aluno | `aluno@demo.edu` | `Demo@123` |
| Professor | `professor@demo.edu` | `Demo@123` |

Após a primeira carga, use `SEED_ENABLED=false`.

## 6. Validação rápida

1. Entre como secretaria e confira pessoas, cursos, disciplinas e períodos.
2. Entre como aluno, selecione uma oferta e confirme a matrícula.
3. Entre como professor e confira o aluno na turma.
4. Volte como aluno e cancele a matrícula durante o período aberto.
5. Consulte a API em `http://localhost:8080/swagger-ui.html`.

## 7. Testes e builds

```powershell
cd backend
mvn verify

cd ../frontend
npm ci
npm run lint
npm run build
```

Se o PowerShell bloquear `npm.ps1`, execute os mesmos comandos com `npm.cmd`, por exemplo `npm.cmd run dev`.

## Solução de problemas

- `localhost:27017`: o arquivo `backend/.env` não foi encontrado ou a URI não foi preenchida.
- `DNS name not found`: o hostname ainda é o exemplo; copie o endereço real em **Connect → Drivers**.
- `Authentication failed`: redefina a senha do Database User, codifique caracteres especiais e confirme `authSource=admin`.
- erro de CORS: confirme `CORS_ALLOWED_ORIGINS=http://localhost:5173` e reinicie o back-end.
- porta 8080 ocupada: encerre a instância anterior com `Ctrl+C`.
