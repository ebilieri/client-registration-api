# Exemplos de Requisições - API de Cadastro de Clientes

## 📋 Exemplos de JSON para Testes

### ✅ Exemplo 1 - Cliente Completo com Passaporte
```json
{
  "nome": "João Silva",
  "dataNascimento": "1990-05-15",
  "celular": "11987654321",
  "cpf": "12345678909",
  "numeroPassaporte": "AB123456"
}
```

### ✅ Exemplo 2 - Cliente Sem Passaporte
```json
{
  "nome": "Maria Santos",
  "dataNascimento": "1985-08-20",
  "celular": "21999887766",
  "cpf": "11144477735"
}
```

### ✅ Exemplo 3 - Cliente com Celular 10 dígitos (sem 9)
```json
{
  "nome": "Pedro Oliveira",
  "dataNascimento": "1995-12-10",
  "celular": "4733221100",
  "cpf": "52998224725",
  "numeroPassaporte": "XY987654"
}
```

### ✅ Exemplo 4 - Cliente com CPF Formatado (será limpo automaticamente)
```json
{
  "nome": "Ana Costa",
  "dataNascimento": "2000-01-30",
  "celular": "85988776655",
  "cpf": "123.456.789-09"
}
```

---

## 🧪 CPFs Válidos para Teste

Use estes CPFs que passam na validação dos dígitos verificadores:

- `12345678909`
- `11144477735`
- `52998224725`
- `00000000191`
- `11111111111` (será rejeitado - todos dígitos iguais)

---

## ❌ Exemplos de Erros Comuns

### Erro: Nome muito curto
```json
{
  "nome": "Jo",
  "dataNascimento": "1990-05-15",
  "celular": "11987654321",
  "cpf": "12345678909"
}
```
**Resposta:**
```json
{
  "status": "error",
  "message": "Erro de validação",
  "errors": {
    "nome": "Nome deve ter no mínimo 3 caracteres"
  }
}
```

### Erro: Data de nascimento futura
```json
{
  "nome": "João Silva",
  "dataNascimento": "2030-05-15",
  "celular": "11987654321",
  "cpf": "12345678909"
}
```
**Resposta:**
```json
{
  "status": "error",
  "message": "Erro de validação",
  "errors": {
    "dataNascimento": "Data de nascimento não pode ser futura"
  }
}
```

### Erro: Celular inválido
```json
{
  "nome": "João Silva",
  "dataNascimento": "1990-05-15",
  "celular": "119876543",
  "cpf": "12345678909"
}
```
**Resposta:**
```json
{
  "status": "error",
  "message": "Erro de validação",
  "errors": {
    "celular": "Celular deve conter 10 ou 11 dígitos numéricos (DDD + número)"
  }
}
```

### Erro: CPF inválido
```json
{
  "nome": "João Silva",
  "dataNascimento": "1990-05-15",
  "celular": "11987654321",
  "cpf": "12345678900"
}
```
**Resposta:**
```json
{
  "status": "error",
  "message": "Erro de validação",
  "errors": {
    "cpf": "CPF inválido - verifique os dígitos verificadores"
  }
}
```

### Erro: CPF duplicado
```json
{
  "nome": "Outro Cliente",
  "dataNascimento": "1990-05-15",
  "celular": "11987654321",
  "cpf": "12345678909"
}
```
**Resposta:**
```json
{
  "status": "error",
  "message": "CPF já cadastrado no sistema"
}
```

---

## 🔄 Exemplos de Atualização (PUT)

### Atualizar cliente mantendo o mesmo CPF
```http
PUT http://localhost:8080/clientes/1
Content-Type: application/json

{
  "nome": "João Silva Atualizado",
  "dataNascimento": "1990-05-15",
  "celular": "11999998888",
  "cpf": "12345678909",
  "numeroPassaporte": "NEW123456"
}
```

---

## 📊 Exemplo de Resposta de Sucesso

```json
{
  "id": 1,
  "nome": "João Silva",
  "dataNascimento": "1990-05-15",
  "celular": "11987654321",
  "cpf": "123.456.789-09",
  "numeroPassaporte": "AB123456"
}
```

**Observação:** O CPF é retornado formatado na resposta (###.###.###-##)
