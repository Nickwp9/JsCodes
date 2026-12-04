package lab4;

import java.math.BigDecimal;

public abstract class Desert extends Produs {
    private final int gramaj;

    protected Desert(String denumire, BigDecimal pretBaza, int stoc, int gramaj) {
        super(denumire, pretBaza, stoc);
        this.gramaj = gramaj;
    }

    public int getGramaj() { return gramaj; }

    @Override
    public final String categorie() { return "Desert"; }
}
