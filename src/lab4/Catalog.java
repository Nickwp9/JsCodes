package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Catalog {
    private final List<Produs> produse = new ArrayList<>();

    public void adauga(Produs p) { produse.add(p); }

    public List<Produs> produse() { return Collections.unmodifiableList(produse); }

    public Produs gaseste(String denumire) {
        return produse.stream()
                .filter(p -> p.getDenumire().equals(denumire))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Produs inexistent: " + denumire));
    }

    public void afiseaza() { afiseaza(Comparator.naturalOrder()); }

    public void afiseaza(Comparator<Produs> ordine) {
        produse.stream().sorted(ordine).forEach(p -> System.out.println("  " + p));
    }

    public BigDecimal valoareStoc() {
        BigDecimal suma = BigDecimal.ZERO;
        for (Produs p : produse)
            suma = suma.add(p.pretFinal().multiply(BigDecimal.valueOf(p.getStoc())));
        return suma.setScale(2, RoundingMode.HALF_UP);
    }

    public List<Produs> dinCategoria(String categorie) {
        return produse.stream().filter(p -> p.categorie().equalsIgnoreCase(categorie)).toList();
    }

    public List<Produs> top(int k, Comparator<Produs> criteriu) {
        return produse.stream().sorted(criteriu).limit(k).toList();
    }
}
