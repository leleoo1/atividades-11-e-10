# Aula 10 – Testes em Aplicações Spring Boot

Requisitos: Java 21 e Maven. Os testes NÃO precisam de banco (usam Mockito e @WebMvcTest).

```
mvn test
```

- `PedidoServiceTest`: cliente existente; cliente inexistente (`Optional.empty()`); `verify(pedidoRepository, never()).save(any())`
- `PedidoControllerTest`: `POST /pedidos` válido (201); inválido `{ "clienteId": null, "valorTotal": -10 }` (400); cliente inexistente (404)
