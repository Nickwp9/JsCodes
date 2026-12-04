package lab4;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Catalog catalog = creeazaCatalog();

        titlu("E1. Produsele standului (ordinea naturală)");
        catalog.afiseaza();

        titlu("E2. Capacitățile produselor");
        for (Produs p : catalog.produse()) {
            System.out.println("  " + p.getDenumire() + ":");
            if (p instanceof Personalizabil pers)
                System.out.println("     - " + pers.descriereExtra());
            if (p instanceof CuValabilitate val)
                System.out.println("     - valabil până la " + val.dataExpirarii()
                        + " (" + val.zileRamase(Parametri.ZIUA) + " zile rămase)");
        }

        titlu("E3. Catalogul polimorf");
        System.out.println("  Valoarea stocului: " + catalog.valoareStoc() + " lei");
        System.out.println("  Categoria Desert:");
        catalog.dinCategoria("Desert").forEach(p -> System.out.println("     " + p.getDenumire()));

        titlu("E4. Ordonare după prețul final");
        catalog.afiseaza(Produs.DUPA_PRET);

        RegulaReducere procent = new ReducereProcent(Parametri.PROCENT_FIX);
        RegulaReducere prag = new ReducerePrag(BigDecimal.valueOf(Parametri.PRAG_LEI), new BigDecimal("15.00"));
        RegulaReducere proprie = new RegulaProprieStand();
        RegulaReducere combo = RegulaReducere.cuNume("Combo băutură + desert (-5 lei)",
                c -> c.contineCategoria("Băutură") && c.contineCategoria("Desert")
                        ? new BigDecimal("5.00") : BigDecimal.ZERO);

        titlu("E5. Aceeași comandă, reguli diferite");
        Comanda test = new Comanda()
                .adauga(catalog.gaseste("Latte"), 2)
                .adauga(catalog.gaseste("Cheesecake"), 1);
        for (RegulaReducere r : List.of(procent, prag, proprie, combo))
            new Bon(0, test, r).afiseaza();

        titlu("E6. O zi la stand");
        ZiLaStand zi = new ZiLaStand(catalog);
        zi.ruleazaZiua(List.of(procent, prag, proprie, combo));
        zi.inchide();

        titlu("E4. Ordonare după vânzări (după închiderea zilei)");
        catalog.afiseaza(Produs.DUPA_VANZARI);
    }

    private static Catalog creeazaCatalog() {
        Catalog c = new Catalog();
        c.adauga(new Cafea("Espresso", new BigDecimal("25"), 50, Marime.MIC));
        c.adauga(new Cafea("Latte", new BigDecimal("35"), 40, Marime.MARE));
        c.adauga(new Ceai("Ceai verde", new BigDecimal("20"), 30, 300));
        c.adauga(new Ciocolata("Ciocolată caldă", new BigDecimal("30"), 20, 250));
        c.adauga(new Prajitura("Cheesecake", new BigDecimal("45"), 15, 150, LocalDate.of(2026, 12, 5)));
        c.adauga(new Croissant("Croissant cu unt", new BigDecimal("18"), 25, 80, LocalDate.of(2026, 12, 3)));
        return c;
    }

    private static void titlu(String t) {
        System.out.println("\n========== " + t + " ==========");
    }
}
