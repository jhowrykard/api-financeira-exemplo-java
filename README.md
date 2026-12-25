# api-financeira-exemplo-java

Exemplo educacional em **Java 17** de uma estrutura de serviço financeiro com separação de responsabilidades e uso de `BigDecimal` para precisão monetária (sem erros de ponto flutuante).

## Estrutura

```text
src/main/java/br/com/techzip/financeiro/
  Lancamento.java                # Modelo imutável de entrada/saída
  ResumoFinanceiroService.java   # Cálculo de saldo total e por categoria
```

## Boas práticas demonstradas

- Uso de **`BigDecimal`** para valores monetários (evitando imprecisão de `double`/`float`).
- **`record`** do Java 17 para modelos imutáveis e claros.
- Validações explícitas no domínio (valor positivo e data obrigatória).
- Cálculo de **saldo por categoria** e **filtro por período**.

> **Nota:** todos os exemplos utilizam dados fictícios e servem como referência técnica de arquitetura e aprendizado contínuo em Back-end com Java.

## Como compilar

```bash
mvn test-compile
```

## Sobre

Mantido por **Jhonatan Rykard** — [Tech Zip / Zip Gestão Dev](https://tech.zipgestao.com.br).

- Formulário rápido para projetos sob medida: [tech.zipgestao.com.br/briefing](https://tech.zipgestao.com.br/briefing)
- Instagram: [@zipgestao.dev](https://www.instagram.com/zipgestao.dev/)
