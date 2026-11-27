# Baozi Store API

API REST para o controle básico de clientes, produtos e pedidos da Baozi Store, uma pequena loja que vende pão chinês.

Trabalho da disciplina de Desenvolvimento Web Back-End (Uninter).

## Funcionalidades

- Cadastro, listagem, consulta por ID e exclusão de **clientes**
- Cadastro, listagem, consulta por ID e exclusão de **produtos**
- Registro, listagem, consulta por ID e exclusão de **pedidos** (um cliente compra um produto em determinada quantidade)

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Spring Web (endpoints REST em JSON)
- Spring Data JPA
- H2 (banco relacional em memória)
- Maven

## Estrutura do projeto

```
src/main/java/br/uninter/baozistore
├── model        # Entidades JPA: Cliente, Produto, Pedido
├── repository   # Interfaces JpaRepository
└── controller   # Endpoints REST
```

## Como executar

Pré-requisitos: Java 21 e Maven.

```bash
git clone https://github.com/SEU_USUARIO/baozistore.git
cd baozistore
./mvnw spring-boot:run
```

## Endpoints

Os três recursos seguem o mesmo padrão:

| Método | URL              | Descrição                    |
|--------|------------------|------------------------------|
| POST   | /clientes        | Cadastra um cliente          |
| GET    | /clientes        | Lista todos os clientes      |
| GET    | /clientes/{id}   | Consulta um cliente pelo ID  |
| DELETE | /clientes/{id}   | Apaga um cliente pelo ID     |

O mesmo vale para `/produtos` e `/pedidos`.

Exemplos de corpo para o POST:

```json
{"nome": "Ana Heloísa", "clienteDesde": "2026-11-27"}
```

```json
{"nome": "Baozi de carne", "preco": 5.50, "estoque": true}
```

```json
{"idCliente": 1, "idProduto": 1, "quantidade": 2}
```
