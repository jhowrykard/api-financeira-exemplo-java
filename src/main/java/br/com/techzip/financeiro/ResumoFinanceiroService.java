package br.com.techzip.financeiro;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ResumoFinanceiroService {

    public List<Lancamento> filtrarPorPeriodo(
        List<Lancamento> lancamentos,
        LocalDate inicio,
        LocalDate fim
    ) {
        return lancamentos.stream()
            .filter(l -> !l.data().isBefore(inicio) && !l.data().isAfter(fim))
            .toList();
    }

    public BigDecimal calcularSaldo(List<Lancamento> lancamentos) {
        return lancamentos.stream()
            .map(Lancamento::valorComSinal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<String, BigDecimal> calcularSaldoPorCategoria(List<Lancamento> lancamentos) {
        return lancamentos.stream()
            .collect(Collectors.groupingBy(
                Lancamento::categoria,
                Collectors.reducing(
                    BigDecimal.ZERO,
                    Lancamento::valorComSinal,
                    BigDecimal::add
                )
            ));
    }
}
