package br.com.techzip.financeiro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Lancamento(
    String descricao,
    String categoria,
    Tipo tipo,
    BigDecimal valor,
    LocalDate data
) {
    public enum Tipo {
        ENTRADA,
        SAIDA
    }

    public Lancamento {
        Objects.requireNonNull(descricao, "A descrição é obrigatória.");
        Objects.requireNonNull(categoria, "A categoria é obrigatória.");
        Objects.requireNonNull(tipo, "O tipo do lançamento é obrigatório.");
        Objects.requireNonNull(valor, "O valor é obrigatório.");
        Objects.requireNonNull(data, "A data é obrigatória.");

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
    }

    public BigDecimal valorComSinal() {
        return tipo == Tipo.ENTRADA ? valor : valor.negate();
    }
}
