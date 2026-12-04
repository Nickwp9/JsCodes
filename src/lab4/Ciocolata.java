package lab4;

import java.math.BigDecimal;
import java.util.List;

public class Ciocolata extends Bautura implements Personalizabil {
    public Ciocolata(String denumire, BigDecimal pretBaza, int stoc, int volumMl) {
        super(denumire, pretBaza, stoc, volumMl);
    }

    @Override
    public BigDecimal pretFinal() { return getPretBaza(); }

    @Override
    public List<String> extraDisponibile() { return List.of("frișcă", "marshmallow"); }

    @Override
    public BigDecimal pretExtra() { return new BigDecimal("4.00"); }
}
