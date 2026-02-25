# 💰 MAGO ACCOUNT

Sistema backend para simulação de transações bancárias entre contas, com foco na garantia das propriedades **ACID** em operações financeiras.

O projeto demonstra na prática como garantir **integridade de dados e consistência transacional** durante transferências entre contas, evitando inconsistências mesmo em cenários de erro.

---

## 🚀 Objetivo

Implementar um sistema de transferência entre contas que:

- Garanta atomicidade da transação
- Evite saldo negativo
- Execute rollback automático em caso de falha
- Preserve consistência no banco de dados

---

## 🧠 Conceitos Aplicados

O projeto foi construído com base nas propriedades **ACID**:

- **Atomicidade** → a transação acontece por completo ou não acontece
- **Consistência** → o saldo nunca entra em estado inválido
- **Isolamento** → operações simultâneas não corrompem dados
- **Durabilidade** → dados persistem após confirmação

---

## ⚙️ Regra de Negócio

Durante uma transferência:

1. O sistema verifica o saldo da conta origem
2. Caso o valor seja maior que o saldo:
    - A operação é cancelada
    - Nenhuma alteração é persistida
    - O sistema retorna erro
3. Caso válido:
    - Debita da conta origem
    - Credita na conta destino
    - Confirma a transação

---

## 🔄 Exemplo de Falha com Rollback

Se uma conta possui saldo **100** e tenta transferir **150**:

- Erro: saldo insuficiente
- Rollback executado
- Saldo permanece 100


---

## 🏗️ Arquitetura

Camadas principais:

- **Controller** → expõe endpoints REST
- **Service** → regras de negócio e transações
- **Repository** → acesso ao banco
- **Database** → persistência

---

## 🛠️ Tecnologias

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Lombok

---

## 🔐 Transações

O controle transacional é feito via:

```java
@Transactional
public void transfer(Account from, Account to, Double amount)
```
# ▶️ Executando o Projeto
### 1️⃣ Clonar repositório
```bash
git clone https://github.com/miqueiasmedeiros/UNIPDS-ACCOUNT.git
```
### 2️⃣ Rodar aplicação
```bash
mvn spring-boot:run
```
# 👨‍💻 Autor
### Miquéias Medeiros
[Linkedin](https://www.linkedin.com/in/miqueias-medeiros/)


