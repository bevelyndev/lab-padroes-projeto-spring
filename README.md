# Explorando Padrões de Projetos na Prática com Java

Repositório com as implementações dos padrões de projeto explorados no Lab "Explorando Padrões de Projetos na Prática com Java". Especificamente, este projeto explorou alguns padrões usando o Spring Framework, são eles:
- Singleton
- Strategy/Repository
- Facade

## O que foi adicionado neste projeto

Para evoluir o projeto base e praticar os conceitos na prática, implementei:

- **Novos dados no cadastro do `Cliente`:** `email`, `telefone`, `clienteVip` e `primeiraCompra`.
- **Regra de desconto usando o padrão Strategy:**
  - `DescontoStrategy`: interface que define o contrato `calcularDesconto(Cliente, double)`.
  - `DescontoComumStrategy`: aplica **10% de desconto** apenas na primeira compra (atualizando `primeiraCompra` para `false`); nas compras seguintes, o desconto é `0`.
  - `DescontoVipStrategy`: aplica **5% de desconto** em todas as compras para clientes VIP.
- **Integração na API (`ClienteService`, `ClienteServiceImpl` e `ClienteRestController`):**
  - Novo endpoint `GET /clientes/{id}/desconto?valorCompra=...` para calcular o desconto de um cliente pelo `id`.

## Como rodar e testar

1. Execute a classe `Application.java`.
2. Com o projeto rodando, acesse `http://localhost:8080/swagger-ui.html` no navegador.
3. Cadastre um cliente em `POST /clientes` e teste o cálculo na rota `GET /clientes/{id}/desconto`.