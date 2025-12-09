# API REST de Cadastro de Clientes

API REST completa desenvolvida em Java com Spring Boot para gerenciamento de cadastro de clientes com integração MySQL.

## 🚀 Tecnologias Utilizadas

- **Java 17+**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **MySQL 8.0**
- **Bean Validation**
- **Maven**

## 📋 Funcionalidades

- ✅ Cadastro de clientes com validação completa
- ✅ Validação real de CPF (dígitos verificadores)
- ✅ Listagem de todos os clientes
- ✅ Busca de cliente por ID
- ✅ Atualização de dados do cliente
- ✅ Remoção de cliente
- ✅ Tratamento global de exceções

## 🗂️ Estrutura do Projeto

```
client-registration-api/
├── src/main/java/com/example/clientapi/
│   ├── ClientApiApplication.java          # Classe principal
│   ├── controller/
│   │   └── ClienteController.java         # Endpoints REST
│   ├── service/
│   │   └── ClienteService.java            # Regras de negócio
│   ├── repository/
│   │   └── ClienteRepository.java         # Acesso ao banco
│   ├── model/
│   │   └── Cliente.java                   # Entidade JPA
│   ├── dto/
│   │   ├── ClienteRequestDTO.java         # DTO de requisição
│   │   └── ClienteResponseDTO.java        # DTO de resposta
│   ├── validator/
│   │   ├── ValidCpf.java                  # Annotation customizada
│   │   └── CpfValidator.java              # Validador de CPF
│   └── exception/
│       └── GlobalExceptionHandler.java    # Tratamento de erros
└── src/main/resources/
    └── application.properties              # Configurações
```

## ⚙️ Configuração

### 1. Banco de Dados MySQL

Certifique-se de ter o MySQL instalado e rodando. Crie o banco de dados (ou deixe o Spring criar automaticamente):

```sql
CREATE DATABASE clientes_db;
```

### 2. Configurar application.properties

Edite o arquivo `src/main/resources/application.properties` com suas credenciais:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clientes_db
spring.datasource.username=root
spring.datasource.password=sua_senha_aqui
```

### 3. Executar a Aplicação

```bash
mvn spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

## 📡 Endpoints da API

### 1. Criar Cliente
```http
POST http://localhost:8080/clientes
Content-Type: application/json

{
  "nome": "João Silva",
  "dataNascimento": "1990-05-15",
  "celular": "11987654321",
  "cpf": "12345678909",
  "numeroPassaporte": "AB123456"
}
```

### 2. Listar Todos os Clientes
```http
GET http://localhost:8080/clientes
```

### 3. Buscar Cliente por ID
```http
GET http://localhost:8080/clientes/1
```

### 4. Atualizar Cliente
```http
PUT http://localhost:8080/clientes/1
Content-Type: application/json

{
  "nome": "João Silva Atualizado",
  "dataNascimento": "1990-05-15",
  "celular": "11987654321",
  "cpf": "12345678909",
  "numeroPassaporte": "AB123456"
}
```

### 5. Deletar Cliente
```http
DELETE http://localhost:8080/clientes/1
```

## ✅ Validações Implementadas

### Cliente
- **Nome**: Obrigatório, mínimo 3 caracteres
- **Data de Nascimento**: Obrigatória, não pode ser futura
- **Celular**: Obrigatório, 10 ou 11 dígitos (DDD + número)
- **CPF**: 
  - Obrigatório
  - 11 dígitos numéricos
  - Validação dos dígitos verificadores (algoritmo real)
  - Único no banco de dados
- **Número do Passaporte**: Opcional, mínimo 6 caracteres se informado

## 📝 Exemplos de JSON

### Exemplo Válido
```json
{
  "nome": "Maria Santos",
  "dataNascimento": "1985-08-20",
  "celular": "11999887766",
  "cpf": "12345678909",
  "numeroPassaporte": "CD789012"
}
```

### CPFs Válidos para Teste
- `12345678909`
- `11144477735`
- `52998224725`

### Resposta de Sucesso (201 Created)
```json
{
  "id": 1,
  "nome": "Maria Santos",
  "dataNascimento": "1985-08-20",
  "celular": "11999887766",
  "cpf": "123.456.789-09",
  "numeroPassaporte": "CD789012"
}
```

### Resposta de Erro de Validação (400 Bad Request)
```json
{
  "status": "error",
  "message": "Erro de validação",
  "errors": {
    "cpf": "CPF inválido - verifique os dígitos verificadores",
    "nome": "Nome deve ter no mínimo 3 caracteres"
  }
}
```

## 🔍 Testando a API

### Usando cURL

```bash
# Criar cliente
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "dataNascimento": "1990-05-15",
    "celular": "11987654321",
    "cpf": "12345678909",
    "numeroPassaporte": "AB123456"
  }'

# Listar todos
curl http://localhost:8080/clientes

# Buscar por ID
curl http://localhost:8080/clientes/1

# Deletar
curl -X DELETE http://localhost:8080/clientes/1
```

## 🛠️ Compilar o Projeto

```bash
# Compilar
mvn clean install

# Executar testes
mvn test

# Gerar JAR
mvn package
```

O arquivo JAR será gerado em: `target/client-registration-api-1.0.0.jar`

## 📦 Dependências Principais

```xml
<dependencies>
    <!-- Spring Boot Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- Spring Data JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- MySQL Connector -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
    </dependency>
    
    <!-- Bean Validation -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>
</dependencies>
```

## 🎯 Próximos Passos / Melhorias

- [ ] Adicionar paginação na listagem
- [ ] Implementar busca por CPF
- [ ] Adicionar testes unitários e de integração
- [ ] Implementar autenticação e autorização (Spring Security)
- [ ] Adicionar documentação Swagger/OpenAPI
- [ ] Implementar logs estruturados
- [ ] Adicionar cache com Redis

## 👨‍💻 Autor

Desenvolvido como exemplo de API REST completa com Spring Boot.

## 📄 Licença

Este projeto está sob a licença MIT.
