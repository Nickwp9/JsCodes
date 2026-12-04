package lab4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ZiLaStand {
    private final Catalog catalog;
    private final List<Bon> bonuri = new ArrayList<>();
    private int urmatorulNumar = 1;

    public ZiLaStand(Catalog catalog) { this.catalog = catalog; }

    public Bon serveste(Comanda comanda, List<RegulaReducere> reguli) {
        Bon bon = new Bon(urmatorulNumar++, comanda, reguli);
        comanda.finalizeaza();
        bonuri.add(bon);
        bon.afiseaza();
        return bon;
    }

    public void ruleazaZiua(List<RegulaReducere> reguli) {
        serveste(new Comanda().adauga(p("Latte"), 2).adauga(p("Cheesecake"), 1), reguli);
        serveste(new Comanda().adauga(p("Espresso"), 1), reguli);
        serveste(new Comanda().adauga(p("Ceai verde"), 1).adauga(p("Croissant cu unt"), 1), reguli);
        serveste(new Comanda().adauga(p("Latte"), 3).adauga(p("Croissant cu unt"), 1), reguli);
        serveste(new Comanda().adauga(p("Ciocolată caldă"), 2), reguli);
        serveste(new Comanda().adauga(p("Croissant cu unt"), 4).adauga(p("Espresso"), 1), reguli);
    }

    public void inchide() {
        BigDecimal incasari = BigDecimal.ZERO;
        BigDecimal totalReduceri = BigDecimal.ZERO;
        Map<String, BigDecimal> peReguli = new TreeMap<>();
        for (Bon b : bonuri) {
            incasari = incasari.add(b.totalDePlata());
            if (b.getReducere().signum() > 0) {
                totalReduceri = totalReduceri.add(b.getReducere());
                peReguli.merge(b.getRegulaAplicata(), b.getReducere(), BigDecimal::add);
            }
        }
        System.out.println("===== Raportul zilei " + Parametri.ZIUA + " =====");
        System.out.println("Bonuri emise:  " + bonuri.size());
        System.out.println("Încasări:      " + incasari + " lei");
        System.out.println("Reduceri acordate: " + totalReduceri + " lei, dintre care:");
        peReguli.forEach((regula, suma) -> System.out.println("   " + regula + ": " + suma + " lei"));
        System.out.println("Top " + Parametri.TOP_K + " după vânzări:");
        for (Produs p : catalog.top(Parametri.TOP_K, Produs.DUPA_VANZARI))
            System.out.println("   " + p.getDenumire() + " – " + p.getVandute() + " buc.");
        System.out.println("Valoarea stocului rămas: " + catalog.valoareStoc() + " lei");
    }

    private Produs p(String denumire) { return catalog.gaseste(denumire); }
}
