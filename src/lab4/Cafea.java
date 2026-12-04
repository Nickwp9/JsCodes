package lab4;

import java.math.BigDecimal;
import java.util.List;

public class Cafea extends Bautura implements Personalizabil {
    private final Marime marime;

    public Cafea(String denumire, BigDecimal pretBaza, int stoc, Marime marime) {
        super(denumire, pretBaza, stoc, marime.volumMl());
        this.marime = marime;
    }

    @Override
    public BigDecimal pretFinal() {
        return rotunjit(getPretBaza().multiply(marime.factor()));
    }

    @Override
    public List<String> extraDisponibile() {
        return List.of("lapte de ovăz", "sirop de vanilie", "shot extra");
    }

    @Override
    public BigDecimal pretExtra() { return new BigDecimal("5.00"); }
}
