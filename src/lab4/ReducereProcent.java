package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ReducereProcent implements RegulaReducere {
    private final int procent;

    public ReducereProcent(int procent) { this.procent = procent; }

    @Override
    public BigDecimal reducere(Comanda c) {
        return c.total().multiply(BigDecimal.valueOf(procent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    @Override
    public String nume() { return "Procent fix " + procent + "%"; }
}
