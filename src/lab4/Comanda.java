package lab4;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comanda {
    private final List<LinieComanda> linii = new ArrayList<>();

    public Comanda adauga(Produs produs, int cantitate) {
        linii.add(new LinieComanda(produs, cantitate));
        return this;
    }

    public List<LinieComanda> linii() { return Collections.unmodifiableList(linii); }

    public BigDecimal total() {
        return linii.stream().map(LinieComanda::valoare)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public int numarBucati() {
        return linii.stream().mapToInt(LinieComanda::cantitate).sum();
    }

    public boolean contineCategoria(String categorie) {
        return linii.stream().anyMatch(l -> l.produs().categorie().equals(categorie));
    }

    public BigDecimal pretUnitarMinim() {
        return linii.stream().map(l -> l.produs().pretFinal())
                .min(Comparator.naturalOrder()).orElse(BigDecimal.ZERO);
    }

    public void finalizeaza() {
        for (LinieComanda l : linii)
            if (l.cantitate() > l.produs().getStoc())
                throw new IllegalStateException("Stoc insuficient: " + l.produs().getDenumire());
        for (LinieComanda l : linii) l.produs().vinde(l.cantitate());
    }
}
