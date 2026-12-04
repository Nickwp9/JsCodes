package lab4;

import java.math.BigDecimal;

@FunctionalInterface
public interface RegulaReducere {
    /** Întoarce suma reducerii (nu totalul redus). */
    BigDecimal reducere(Comanda comanda);

    default String nume() { return "Regulă fără nume"; }

    static RegulaReducere cuNume(String nume, RegulaReducere regula) {
        return new RegulaReducere() {
            @Override public BigDecimal reducere(Comanda c) { return regula.reducere(c); }
            @Override public String nume() { return nume; }
        };
    }
}
