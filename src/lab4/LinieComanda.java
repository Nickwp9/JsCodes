package lab4;

import java.math.BigDecimal;

public record LinieComanda(Produs produs, int cantitate) {
    public LinieComanda {
        if (cantitate <= 0) throw new IllegalArgumentException("Cantitate invalidă: " + cantitate);
    }

    public BigDecimal valoare() {
        return produs.pretFinal().multiply(BigDecimal.valueOf(cantitate));
    }
}
