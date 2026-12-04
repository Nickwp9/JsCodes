package lab4;

import java.math.BigDecimal;

public enum Marime {
    MIC("1.0", 200), MEDIU("1.2", 300), MARE("1.4", 400);

    private final BigDecimal factor;
    private final int volumMl;

    Marime(String factor, int volumMl) {
        this.factor = new BigDecimal(factor);
        this.volumMl = volumMl;
    }

    public BigDecimal factor() { return factor; }
    public int volumMl() { return volumMl; }
}
