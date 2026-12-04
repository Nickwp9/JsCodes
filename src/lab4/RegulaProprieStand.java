package lab4;

import java.math.BigDecimal;

/** Regula proprie din lucrarea nr. 3: la 3+ bucăți, cel mai ieftin produs este gratuit. */
public class RegulaProprieStand implements RegulaReducere {
    @Override
    public BigDecimal reducere(Comanda c) {
        return c.numarBucati() >= 3 ? c.pretUnitarMinim() : BigDecimal.ZERO;
    }

    @Override
    public String nume() { return "Regula standului: 1 produs gratis la 3+"; }
}
