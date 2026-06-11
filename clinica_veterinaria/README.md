# Desafio Clínica Veterinária

## Descrição

Desenvolva uma API REST para gerenciamento de animais cadastrados em uma clínica veterinária.

O sistema deve permitir cadastrar, consultar, atualizar e remover animais, além de controlar automaticamente sua situação de atendimento.
Inicialmente, crie um banco de dados com o nome veterinaria e configure a aplicação para utilizá-lo.
---

# Entidade Principal

## Animal

| Campo             | Tipo      | Regras                           |
| ----------------- |-----------| -------------------------------- |
| id                | Long      | Gerado automaticamente           |
| nome              | String    | Obrigatório, mínimo 3 caracteres |
| especie           | String    | Obrigatório                      |
| idade             | Integer   | Deve ser maior ou igual a 0      |
| peso              | Double    | Deve ser maior que 0             |
| codigoProntuario  | String    | Gerado automaticamente           |
| ultimaConsulta    | LocalDate | Gerada no cadastro               |
| statusAtendimento | Status     | Gerado automaticamente           |

---

# Regras de Negócio

O campo `statusAtendimento` deve ser calculado automaticamente:

| Condição               | Status  |
| ---------------------- | ------- |
| idade até 1 ano        | FILHOTE |
| idade entre 2 e 8 anos | ADULTO  |
| idade maior que 8 anos | IDOSO   |

O cliente nunca deve informar o status.

---

# DTOs

## AnimalRequestDTO

Utilizado para cadastro e atualização.

### Campos

| Campo   | Tipo    |
| ------- | ------- |
| nome    | String  |
| especie | String  |
| idade   | Integer |
| peso    | Double  |

---

### Validações Obrigatórias

Utilize:

```java
@NotBlank
```

```java
@Size
```

```java
@NotNull
```

```java
@Positive
```

---

### Regras

#### Nome

* Obrigatório
* Mínimo 3 caracteres
* Máximo 80 caracteres

#### Espécie

* Obrigatório
* Mínimo 3 caracteres

#### Idade

* Obrigatória
* Deve ser maior ou igual a zero

#### Peso

* Obrigatório
* Deve ser maior que zero

---

## AnimalResponseDTO

Utilizado para retorno da API.

### Campos

| Campo             | Tipo    |
| ----------------- |---------|
| id                | Long    |
| nome              | String  |
| especie           | String  |
| idade             | Integer |
| statusAtendimento | Status  |

---

### Regras

Não retornar:

* codigoProntuario
* ultimaConsulta
* peso

---

# Endpoints Obrigatórios

## 1. Cadastrar animal

### POST `api/animais`

### Recebe

```json
{
  "nome": "Rex",
  "especie": "Cachorro",
  "idade": 5,
  "peso": 18.5
}
```

### Retorna

`AnimalResponseDTO`

### Regras

* Validar todos os campos.
* Gerar prontuário automaticamente.
* Gerar status automaticamente.

---

## 2. Buscar todos os animais

### GET `api/animais`

### Retorna

Lista de `AnimalResponseDTO`

---

## 3. Buscar animal por ID

### GET `api/animais/{id}`

### Retorna

`AnimalResponseDTO`

### Regras

* Retornar erro caso o ID não exista.

---

## 4. Atualizar animal

### PUT `api/animais/{id}`

### Recebe

`AnimalRequestDTO`

### Retorna

`AnimalResponseDTO`

### Regras

* Validar os dados recebidos.
* Recalcular o status.
* Retornar erro caso o ID não exista.

---

## 5. Remover animal

### DELETE `api/animais/{id}`

### Regras

* Retornar erro caso o ID não exista.

---

## 6. Buscar animais por espécie

### GET `api/animais/especie/{especie}`

### Exemplo

```http
GET api/animais/especie/Cachorro
```

### Retorna

Lista de `AnimalResponseDTO`

### Regras

* Ignorar maiúsculas e minúsculas.

---

# Estrutura Esperada

```text
controller
service
repository
entity
dto
handler
mapper
```

---

# Repository

O repositório deve possuir um método customizado:

```java
List<Animal> findByEspecieContainingIgnoreCase(String especie);
```

---

# Tratamento de Erros

Implemente tratamento global utilizando:

```java
@ControllerAdvice
```

e

```java
@ExceptionHandler
```

A API deve retornar mensagens claras de erro.

---

# Desafios Extras (Vale pontos bônus)

## Desafio 1

Impedir cadastro de animais com mesmo nome e espécie na mesma clínica.

---

## Desafio 2

Criar endpoint para retornar apenas animais idosos.

```http
GET /animais/idosos
```

---

## Desafio 3

Criar endpoint que retorna a quantidade total de animais cadastrados.

```http
GET /animais/estatisticas/total
```

Resposta:

```json
{
  "totalAnimais": 124
}
```


