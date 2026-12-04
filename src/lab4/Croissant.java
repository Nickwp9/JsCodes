package lab4;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Croissant extends Desert implements CuValabilitate {
    private static final BigDecimal REDUCERE_EXPIRARE = new BigDecimal("0.5");
    private final LocalDate expira;

    public Croissant(String denumire, BigDecimal pretBaza, int stoc, int gramaj, LocalDate expira) {
        super(denumire, pretBaza, stoc, gramaj);
        this.expira = expira;
    }

    @Override
    public BigDecimal pretFinal() {
        return expiraPana(Parametri.ZIUA)
                ? rotunjit(getPretBaza().multiply(REDUCERE_EXPIRARE))
                : getPretBaza();
    }

    @Override
    public LocalDate dataExpirarii() { return expira; }
}
