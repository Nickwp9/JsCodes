package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class Bon {
    private final int numar;
    private final Comanda comanda;
    private final BigDecimal totalBrut;
    private final BigDecimal reducere;
    private final String regulaAplicata;

    public Bon(int numar, Comanda comanda, RegulaReducere regula) {
        this(numar, comanda, List.of(regula));
    }

    public Bon(int numar, Comanda comanda, List<RegulaReducere> reguli) {
        this.numar = numar;
        this.comanda = comanda;
        this.totalBrut = comanda.total();
        RegulaReducere ceaMaiBuna = null;
        BigDecimal maxim = BigDecimal.ZERO;
        for (RegulaReducere r : reguli) {
            BigDecimal valoare = r.reducere(comanda).min(totalBrut);
            if (valoare.compareTo(maxim) > 0) {
                maxim = valoare;
                ceaMaiBuna = r;
            }
        }
        this.reducere = maxim.setScale(2, RoundingMode.HALF_UP);
        this.regulaAplicata = ceaMaiBuna == null ? "—" : ceaMaiBuna.nume();
    }

    public BigDecimal getTotalBrut() { return totalBrut; }
    public BigDecimal getReducere() { return reducere; }
    public String getRegulaAplicata() { return regulaAplicata; }
    public BigDecimal totalDePlata() { return totalBrut.subtract(reducere); }

    public void afiseaza() {
        System.out.println("--- Bon nr. " + numar + " ---");
        for (LinieComanda l : comanda.linii())
            System.out.printf("  %2d x %-17s %6s = %7s%n",
                    l.cantitate(), l.produs().getDenumire(), l.produs().pretFinal(), l.valoare());
        System.out.printf("  Total brut: %8s lei%n", totalBrut);
        System.out.printf("  Reducere:  -%8s lei (%s)%n", reducere, regulaAplicata);
        System.out.printf("  De plată:   %8s lei%n%n", totalDePlata());
    }
}
