# API REST para Gerenciamento de Alunos e Cursos

## [cite_start]Descrição do Projeto [cite: 104]
Esta é uma API RESTful desenvolvida em Spring Boot para gerenciar o cadastro de cursos e alunos, modelando o relacionamento onde muitos alunos podem estar associados a um curso. A aplicação implementa operações CRUD completas para ambas as entidades e utiliza um banco de dados MariaDB para persistência.

## [cite_start]Instruções para Executar a Aplicação [cite: 105]
1. Clone este repositório: `git clone <URL_DO_SEU_REPOSITORIO>`
2. Certifique-se de ter o Java 17+ e o MariaDB instalados.
3. Crie um banco de dados no MariaDB com o nome `universidade`.
4. No arquivo `src/main/resources/application.properties`, altere as propriedades `spring.datasource.username` e `spring.datasource.password` com suas credenciais do MariaDB.
5. Execute a aplicação a partir da sua IDE ou via terminal com o comando: `./mvnw spring-boot:run`

## [cite_start]Exemplos de Requisições [cite: 107]

### Cadastrar um novo Curso
`POST /cursos`
```json
{
    "nome": "Engenharia de Software",
    "cargaHoraria": 3600
}
```

### Cadastrar um novo Aluno
`POST /alunos`
```json
{
    "nome": "Carlos Pereira",
    "email": "carlos.p@exemplo.com",
    "dataNascimento": "2001-10-20",
    "curso": {
        "id": 1
    }
}
```
