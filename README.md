# Baozi Store API

**Aluna:** Weslânia Soares  
**RU:** 5202727

## Sobre
Este projeto foi desenvolvido para simular uma pequena loja de pão chinês, chamada Baozi Store.

A aplicação permite cadastrar e consultar clientes, produtos e pedidos, ajudando a organizar as informações da loja.

Para o desenvolvimento, foram utilizados Java 17, Spring Boot, Spring Data JPA, Maven e o banco de dados H2.

## O que é necessário para executar

- Java JDK 17 ou superior;
- Visual Studio Code;
- Extensão Extension Pack for Java;
- Extensão Spring Boot Extension Pack;
- Maven.

## Como iniciar o projeto

1. Abrir a pasta `baozi-store` no VS Code.
2. Aguardar o carregamento do projeto Maven.
3. Abrir o terminal integrado do VS Code.
4. Executar o comando:

   `mvn spring-boot:run`

5. Aguardar a inicialização da aplicação.
6. Acessar a API pelo endereço:

   `http://localhost:8080`

## Banco de dados

O projeto utiliza o banco de dados H2 para armazenar as informações cadastradas.

**Dados de acesso:**

- **JDBC URL:** `jdbc:h2:file:./data/baozistore`
- **Usuário:** `sa`
- **Senha:** deixar em branco
- **Console:** `http://localhost:8080/h2-console`

## Endpoints da API

A API possui operações para trabalhar com três partes: clientes, produtos e pedidos.

| Entidade | Método | Endereço | Função |
|---|---|---|---|
| Cliente | POST | `/clientes` | Cadastrar cliente |
| Cliente | GET | `/clientes` | Listar clientes |
| Cliente | GET | `/clientes/{id}` | Buscar cliente pelo ID |
| Cliente | DELETE | `/clientes/{id}` | Excluir cliente |
| Produto | POST | `/produtos` | Cadastrar produto |
| Produto | GET | `/produtos` | Listar produtos |
| Produto | GET | `/produtos/{id}` | Buscar produto pelo ID |
| Produto | DELETE | `/produtos/{id}` | Excluir produto |
| Pedido | POST | `/pedidos` | Cadastrar pedido |
| Pedido | GET | `/pedidos` | Listar pedidos |
| Pedido | GET | `/pedidos/{id}` | Buscar pedido pelo ID |
| Pedido | DELETE | `/pedidos/{id}` | Excluir pedido |

## Exemplos de cadastro

Os exemplos abaixo mostram os dados enviados nas requisições pelo Postman.

### Cadastro de cliente — POST /clientes

O cliente foi cadastrado utilizando o nome acompanhado do RU, conforme solicitado no trabalho.

```json
{
  "nome": "Weslânia Soares5202727",
  "clienteDesde": "2026-11-30"
}
```

### Cadastro de produto — POST /produtos

O produto escolhido para representar a loja foi o pão chinês tradicional, vendido por unidade.

```json
{
  "nome": "Pão Chinês Tradicional",
  "preco": 8.50,
  "estoque": true
}
```

### Cadastro de pedido — POST /pedidos

Após cadastrar o cliente e o produto, é possível registrar um pedido. Para isso, são informados os IDs gerados pela aplicação e a quantidade desejada.

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```

Nesse exemplo, o cliente realizou um pedido de três unidades de pão chinês tradicional. Considerando o preço unitário de R$ 8,50, o valor total é de R$ 25,50.

## Testes realizados no Postman

Utilizei o Postman para testar as requisições e verificar se a API estava funcionando corretamente.

A sequência de testes foi:

1. Importar a coleção de requisições localizada na pasta `postman`.
2. Iniciar a aplicação pelo VS Code.
3. Fazer o cadastro de um cliente.
4. Fazer o cadastro de um produto.
5. Cadastrar um pedido utilizando os IDs gerados.
6. Consultar os registros utilizando as requisições GET.
7. Testar a exclusão dos registros utilizando DELETE.

As exclusões devem ser feitas com atenção: quando um pedido está relacionado a um cliente e a um produto, é necessário excluir primeiro o pedido.

As capturas de tela dos testes realizados estão salvas na pasta `docs`.

## Algumas regras

Durante o desenvolvimento, foram consideradas as seguintes regras:

- O nome do cliente deve conter o nome acompanhado do RU, conforme a proposta
- O produto escolhido é o pão chinês tradicional, vendido por unidade.
- O campo `estoque` indica se o produto está disponível para venda. O valor `true` significa disponível e `false` significa indisponível.
- Cada pedido está relacionado a um cliente e a um produto.
- Para criar um pedido, é necessário informar o ID do cliente, o ID do produto e a quantidade.
- A quantidade do pedido deve ser igual ou maior que 1.
- Não é permitido realizar um pedido de um produto que esteja indisponível.
- O valor total é calculado automaticamente, multiplicando o preço do produto pela quantidade solicitada.
- O estoque é tratado como um campo de disponibilidade (`Boolean`), sem controle da quantidade de unidades disponíveis.

## Organização das pastas

O projeto foi organizado para facilitar a localização dos arquivos:

- `model`: contém as classes Cliente, Produto e Pedido.
- `repository`: contém as interfaces responsáveis pelo acesso aos dados.
- `controller`: contém os endpoints da API.
- `dto`: contém os objetos utilizados na entrada e saída de dados dos pedidos.
- `docs`: contém o diagrama de caso de uso e as capturas de tela dos testes.

## Diagrama de caso de uso

O diagrama de caso de uso está salvo na pasta `docs`, no arquivo `caso-de-uso.puml`. Também foi gerada uma imagem do diagrama para facilitar sua visualização.

