# Baozi Store

API REST para cadastrar clientes, produtos e pedidos. A API usa Java 21, Spring Boot, Spring Data JPA e H2 em arquivo. Cada pedido referencia um cliente, um produto e registra a quantidade comprada.

## Executar no IntelliJ IDEA

1. Abra a pasta do projeto ou o arquivo `pom.xml` como projeto Maven.
2. Selecione o JDK 21 e aguarde o IntelliJ baixar as dependências do Maven.
3. Execute a classe `BaoziStoreApplication` pelo botão verde à esquerda do método `main`.

Com Maven instalado, também é possível executar `mvn spring-boot:run`. A URL base é `http://localhost:8080`. Os dados ficam na pasta `dados/`, criada pela aplicação.

## Endpoints

| Recurso | Criar | Listar | Consultar | Excluir |
| --- | --- | --- | --- | --- |
| Clientes | POST /api/clientes | GET /api/clientes | GET /api/clientes/{id} | DELETE /api/clientes/{id} |
| Produtos | POST /api/produtos | GET /api/produtos | GET /api/produtos/{id} | DELETE /api/produtos/{id} |
| Pedidos | POST /api/pedidos | GET /api/pedidos | GET /api/pedidos/{id} | DELETE /api/pedidos/{id} |

O POST responde com HTTP 201 e retorna o registro criado. O GET responde com HTTP 200. O DELETE bem-sucedido responde com HTTP 204. Um ID inexistente retorna HTTP 404 e dados inválidos retornam HTTP 400. A exclusão de cliente ou produto vinculado a um pedido retorna HTTP 409.

## Testar no Postman

Importe a coleção `Baozi_Store.postman_collection.json` que acompanha o trabalho e clique em **Send** em cada requisição, na ordem da coleção. Os três primeiros POSTs preenchem automaticamente as variáveis `clienteId`, `produtoId` e `pedidoId`. Faça as exclusões depois de registrar as listagens e consultas. Exclua primeiro o pedido, pois ele referencia o cliente e o produto.
