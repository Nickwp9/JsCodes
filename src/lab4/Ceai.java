package lab4;

import java.math.BigDecimal;
import java.util.List;

public class Ceai extends Bautura implements Personalizabil {
    public Ceai(String denumire, BigDecimal pretBaza, int stoc, int volumMl) {
        super(denumire, pretBaza, stoc, volumMl);
    }

    @Override
    public BigDecimal pretFinal() { return getPretBaza(); }

    @Override
    public List<String> extraDisponibile() { return List.of("miere", "lămâie"); }

    @Override
    public BigDecimal pretExtra() { return new BigDecimal("3.00"); }
}
