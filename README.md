<h1 align="center">
  🏫 Escola JPA
</h1>

<p align="center">
  Sistema de gerenciamento escolar desenvolvido com <strong>Spring Boot</strong> e <strong>JPA</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Spring_Boot-3.5.11-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" alt="Maven"/>
</p>

---

## 📋 Sobre o Projeto

O **Escola JPA** é um projeto de treinamento em **Java Persistence API (JPA)** que simula um sistema de gerenciamento escolar. Ele expõe uma API REST completa para cadastro e consulta de alunos, professores, cursos, turmas e matrículas.

---

## 🚀 Tecnologias

| Tecnologia            | Versão    |
|-----------------------|-----------|
| Java                  | 21        |
| Spring Boot           | 3.5.11    |
| Spring Data JPA       | —         |
| Spring Web            | —         |
| Spring Validation     | —         |
| Lombok                | —         |
| MySQL                 | —         |
| JUnit                 | —         |

---

## 🗂️ Estrutura do Projeto

```
escolajpa/
└── src/main/java/com/weg/centroweg/escolajpa/
    ├── domain/
    │   ├── entity/        # Entidades JPA (Aluno, Curso, Turma, Professor, Matricula)
    │   └── repository/    # Repositórios Spring Data JPA
    ├── app/
    │   ├── service/       # Regras de negócio
    │   ├── mapper/        # Conversão Entity ↔ DTO
    │   └── dto/           # Data Transfer Objects
    └── infra/
        └── controller/    # Controllers REST
```

---

## 🧩 Entidades

```
┌─────────────┐        ┌──────────────┐        ┌────────────┐
│   Aluno     │        │   Matricula  │        │   Turma    │
│─────────────│  1   * │──────────────│  *   1 │────────────│
│ id          │───────►│ id           │◄───────│ id         │
│ nome        │        │ alunoId      │        │ nome       │
│ email       │        │ turmaId      │        │ cursoId    │
└─────────────┘        └──────────────┘        │ professorId│
                                               └─────┬──────┘
                                                     │
                    ┌────────────┐      ┌────────────┴──────┐
                    │   Curso    │  1   │   Professor        │
                    │────────────│◄─────│────────────────────│
                    │ id         │      │ id                 │
                    │ nome       │      │ nome               │
                    │ cargaHoraria│      │ especialidade      │
                    └────────────┘      └────────────────────┘
```

---

## ⚙️ Pré-requisitos

- **Java 21** ou superior
- **Maven 3.x**
- **MySQL** em execução

---

## 🛠️ Configuração

1. **Clone o repositório**

```bash
git clone https://github.com/kauaafeelix/escola-jpa.git
cd escola-jpa/escolajpa
```

2. **Configure o banco de dados** em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/escolajpa
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

3. **Execute a aplicação**

```bash
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

---

## 📡 Endpoints da API

### 🎓 Alunos — `/alunos`

| Método | Rota          | Descrição              |
|--------|---------------|------------------------|
| GET    | `/alunos`     | Lista todos os alunos  |
| GET    | `/alunos/{id}`| Busca aluno por ID     |
| POST   | `/alunos`     | Cadastra novo aluno    |
| PUT    | `/alunos/{id}`| Atualiza aluno         |
| DELETE | `/alunos/{id}`| Remove aluno           |

### 👨‍🏫 Professores — `/professores`

| Método | Rota               | Descrição                  |
|--------|--------------------|----------------------------|
| GET    | `/professores`     | Lista todos os professores |
| GET    | `/professores/{id}`| Busca professor por ID     |
| POST   | `/professores`     | Cadastra novo professor    |
| PUT    | `/professores/{id}`| Atualiza professor         |
| DELETE | `/professores/{id}`| Remove professor           |

### 📚 Cursos — `/cursos`

| Método | Rota          | Descrição             |
|--------|---------------|-----------------------|
| GET    | `/cursos`     | Lista todos os cursos |
| GET    | `/cursos/{id}`| Busca curso por ID    |
| POST   | `/cursos`     | Cadastra novo curso   |
| PUT    | `/cursos/{id}`| Atualiza curso        |
| DELETE | `/cursos/{id}`| Remove curso          |

### 🏷️ Turmas — `/turmas`

| Método | Rota          | Descrição             |
|--------|---------------|-----------------------|
| GET    | `/turmas`     | Lista todas as turmas |
| GET    | `/turmas/{id}`| Busca turma por ID    |
| POST   | `/turmas`     | Cadastra nova turma   |
| PUT    | `/turmas/{id}`| Atualiza turma        |
| DELETE | `/turmas/{id}`| Remove turma          |

### 📝 Matrículas — `/matriculas`

| Método | Rota              | Descrição                  |
|--------|-------------------|----------------------------|
| GET    | `/matriculas`     | Lista todas as matrículas  |
| GET    | `/matriculas/{id}`| Busca matrícula por ID     |
| POST   | `/matriculas`     | Realiza nova matrícula     |
| PUT    | `/matriculas/{id}`| Atualiza matrícula         |
| DELETE | `/matriculas/{id}`| Cancela matrícula          |

---

## 📦 Exemplo de Requisição

### Cadastrar um Aluno

```http
POST /alunos
Content-Type: application/json

{
  "nome": "João Silva",
  "email": "joao.silva@email.com"
}
```

### Cadastrar um Curso

```http
POST /cursos
Content-Type: application/json

{
  "nome": "Desenvolvimento Web",
  "cargaHoraria": 120
}
```

---

## 🧪 Executando os Testes

```bash
./mvnw test
```

---

## 👤 Autor

Feito com 💙 por **[kauaafeelix](https://github.com/kauaafeelix)**
