package lab4;

import java.math.BigDecimal;

public class ReducerePrag implements RegulaReducere {
    private final BigDecimal prag;
    private final BigDecimal suma;

    public ReducerePrag(BigDecimal prag, BigDecimal suma) {
        this.prag = prag;
        this.suma = suma;
    }

    @Override
    public BigDecimal reducere(Comanda c) {
        return c.total().compareTo(prag) > 0 ? suma : BigDecimal.ZERO;
    }

    @Override
    public String nume() { return "Peste " + prag + " lei (-" + suma + " lei)"; }
}
