package lab4;

import java.math.BigDecimal;

public abstract class Bautura extends Produs {
    private final int volumMl;

    protected Bautura(String denumire, BigDecimal pretBaza, int stoc, int volumMl) {
        super(denumire, pretBaza, stoc);
        this.volumMl = volumMl;
    }

    public int getVolumMl() { return volumMl; }

    @Override
    public final String categorie() { return "Băutură"; }
}
