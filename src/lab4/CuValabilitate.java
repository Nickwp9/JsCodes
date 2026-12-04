package lab4;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public interface CuValabilitate {
    LocalDate dataExpirarii();

    default long zileRamase(LocalDate zi) {
        return ChronoUnit.DAYS.between(zi, dataExpirarii());
    }

    default boolean expiraPana(LocalDate zi) {
        return !dataExpirarii().isAfter(zi);
    }
}
