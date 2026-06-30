# Beneficiário API

API REST desenvolvida em Java e Spring Boot para gerenciamento de beneficiários de um plano de saúde e seus respectivos documentos.

## Objetivo

Esta aplicação foi desenvolvida como parte da avaliação técnica para Desenvolvedor Backend Java, com o objetivo de disponibilizar endpoints REST para manutenção de beneficiários e documentos associados.

## Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* H2 Database
* Maven
* Lombok
* Swagger/OpenAPI

## Arquitetura

O projeto foi desenvolvido utilizando arquitetura em camadas:

* **API (Controller):** exposição dos endpoints REST.
* **Service:** implementação das regras de negócio.
* **Repository:** acesso e persistência dos dados.
* **Domain:** entidades da aplicação.
* **Infra:** integração com banco de dados.

## Modelo de Dados

### Beneficiário

| Campo           | Tipo          |
| --------------- | ------------- |
| id              | UUID          |
| nome            | String        |
| telefone        | String        |
| dataNascimento  | LocalDate     |
| dataInclusao    | LocalDateTime |
| dataAtualizacao | LocalDateTime |

### Documento

| Campo           | Tipo          |
| --------------- | ------------- |
| id              | UUID          |
| tipoDocumento   | String        |
| descricao       | String        |
| dataInclusao    | LocalDateTime |
| dataAtualizacao | LocalDateTime |

### Relacionamento

Um beneficiário pode possuir um ou mais documentos.

## Funcionalidades

### Beneficiário

* Cadastrar beneficiário
* Listar todos os beneficiários
* Buscar beneficiário por ID
* Atualizar beneficiário
* Remover beneficiário

### Documento

* Cadastrar documento para um beneficiário
* Listar documentos de um beneficiário

## Banco de Dados

Foi utilizado o banco de dados H2 em memória para armazenamento dos dados.

### H2 Console

Acesse:

```url
http://localhost:8080/beneficiarios/api/h2-console
```

Configurações:

```text
JDBC URL: jdbc:h2:mem:demodb
User Name: sa
Password:
```

## Como Executar o Projeto

### Pré-requisitos

* Java 17 ou superior
* Maven 3.9 ou superior

### Clonar o Repositório

```bash
git clone <URL_DO_REPOSITORIO>
```

### Executar a Aplicação

```bash
mvn clean install
mvn spring-boot:run
```

Ou execute diretamente a classe principal:

```text
BeneficiarioApiApplication
```

## Configuração

A aplicação utiliza o seguinte context-path:

```text
/beneficiarios/api
```

## Endpoints

### Criar Beneficiário

```http
POST /beneficiarios/api/v1/beneficiario
```

Exemplo de requisição:

```json
{
  "nome": "Heloise Daros",
  "telefone": "(73)98806-9128",
  "dataNascimento": "1998-05-15"
}
```

### Listar Todos os Beneficiários

```http
GET /beneficiarios/api/v1/beneficiario
```

### Buscar Beneficiário por ID

```http
GET /beneficiarios/api/v1/beneficiario/{idBeneficiario}
```

### Atualizar Beneficiário

```http
PATCH /beneficiarios/api/v1/beneficiario/{idBeneficiario}
```

### Remover Beneficiário

```http
DELETE /beneficiarios/api/v1/beneficiario/{idBeneficiario}
```

## Documentação da API

Após iniciar a aplicação, a documentação Swagger pode ser acessada através de:

```url
http://localhost:8080/beneficiarios/api/swagger-ui/index.html
```

ou

```url
http://localhost:8080/beneficiarios/api/swagger-ui.html
```

## Melhorias Futuras

* Implementação de autenticação e autorização.
* Testes unitários e de integração.
* Paginação de resultados.
* Tratamento global de exceções.
* Dockerização da aplicação.
* Banco de dados persistente.

[Avaliacao Ekan - Dev Pleno.pdf](docs/Avaliacao%20Ekan%20-%20Dev%20Pleno.pdf)

## Autor

Projeto desenvolvido por **Heloíse Darós** como parte da avaliação técnica para Desenvolvedor Backend Java.
