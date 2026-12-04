package lab4;

import java.time.LocalDate;

public final class Parametri {
    private Parametri() {}
    public static final int N = 7;                          // numărul de ordine din catalog
    public static final int PROCENT_FIX = 5 + N % 5;        // 7 %
    public static final int PRAG_LEI = 100 + 10 * (N % 4);  // 130 lei
    public static final int TOP_K = 3 + N % 3;              // 4 produse
    public static final LocalDate ZIUA = LocalDate.of(2026, 12, 3);
}
