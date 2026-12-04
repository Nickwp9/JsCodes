package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;

public abstract class Produs implements Comparable<Produs> {
    public static final Comparator<Produs> DUPA_PRET =
            Comparator.comparing(Produs::pretFinal).thenComparing(Comparator.naturalOrder());
    public static final Comparator<Produs> DUPA_VANZARI =
            Comparator.comparingInt(Produs::getVandute).reversed()
                      .thenComparing(Comparator.naturalOrder());

    private final String denumire;
    private final BigDecimal pretBaza;
    private int stoc;
    private int vandute;

    protected Produs(String denumire, BigDecimal pretBaza, int stoc) {
        if (pretBaza.signum() <= 0) throw new IllegalArgumentException("Preț invalid: " + pretBaza);
        if (stoc < 0) throw new IllegalArgumentException("Stoc negativ: " + stoc);
        this.denumire = denumire;
        this.pretBaza = rotunjit(pretBaza);
        this.stoc = stoc;
    }

    public abstract BigDecimal pretFinal();
    public abstract String categorie();

    public void vinde(int cantitate) {
        if (cantitate <= 0 || cantitate > stoc)
            throw new IllegalStateException("Stoc insuficient pentru " + denumire);
        stoc -= cantitate;
        vandute += cantitate;
    }

    public String getDenumire() { return denumire; }
    public BigDecimal getPretBaza() { return pretBaza; }
    public int getStoc() { return stoc; }
    public int getVandute() { return vandute; }

    protected static BigDecimal rotunjit(BigDecimal v) {
        return v.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public int compareTo(Produs alt) {
        return denumire.compareTo(alt.denumire);
    }

    @Override
    public String toString() {
        return String.format("%-17s [%-7s] bază %6s lei | final %6s lei | stoc %3d | vândute %2d",
                denumire, categorie(), pretBaza, pretFinal(), stoc, vandute);
    }
}
