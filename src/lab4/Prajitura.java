package lab4;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Prajitura extends Desert implements Personalizabil, CuValabilitate {
    private final LocalDate expira;

    public Prajitura(String denumire, BigDecimal pretBaza, int stoc, int gramaj, LocalDate expira) {
        super(denumire, pretBaza, stoc, gramaj);
        this.expira = expira;
    }

    @Override
    public BigDecimal pretFinal() { return getPretBaza(); }

    @Override
    public List<String> extraDisponibile() { return List.of("topping fructe de pădure", "topping caramel"); }

    @Override
    public BigDecimal pretExtra() { return new BigDecimal("6.00"); }

    @Override
    public LocalDate dataExpirarii() { return expira; }
}
