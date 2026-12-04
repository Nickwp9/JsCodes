package lab4;

import java.math.BigDecimal;
import java.util.List;

public interface Personalizabil {
    List<String> extraDisponibile();
    BigDecimal pretExtra();

    default String descriereExtra() {
        return "personalizabil cu " + String.join(", ", extraDisponibile())
                + " (+" + pretExtra() + " lei/extra)";
    }
}
