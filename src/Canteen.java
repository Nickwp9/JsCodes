import java.util.Locale;
import java.util.Scanner;

public class Canteen {
    static final double VAT = 0.20;
    static final double DISCOUNT = 0.15, THRESHOLD = 100.0;
    static final int MAX_ITEMS = 5;
    static final Product SOUP = new Product("Zeamă de casă", 24.50), MASH = new Product("Piure cu pârjoală", 46.00);
    static final Product SALAD = new Product("Salată de varză", 18.00), COMPOTE = new Product("Compot", 12.00);
    static final Product[] MENU = {SOUP, MASH, SALAD, COMPOTE};
    static int receiptCount = 0;


    public static void main(String[] args) { Locale.setDefault(Locale.US); demo(); }

    static void menuLoop(Scanner in) {
        double total = 0;
        int opt;
        do {
            System.out.print("Alegeți poziția (1-4, 0 = gata): ");
            opt = read(in);
            switch (opt) {
                case 1: total += 24.50; break;
                case 2: total += 46.00; break;
                case 3: total += 18.00; break;
                case 4: total += 12.00; break;
                case 0: break;
                default: System.out.println("Opțiune inexistentă");
            }
        } while (opt != 0);
        System.out.printf("Total: %.2f lei%nDe plată: %.2f lei%n", total, total > 100 ? total * 0.85 : total);
    }

    static void printMenu() {
        for (int i = 0; i < MENU.length; i++) System.out.printf("%d - %-20s %6.2f lei%n", i + 1, MENU[i].getName(), MENU[i].getPrice());
        System.out.println("0 - Finalizare comandă");
    }

    static double itemPrice(int opt) { return opt >= 1 && opt <= MENU.length ? MENU[opt - 1].getPrice() : 0; }

    static double applyDiscount(double total) { return total > THRESHOLD ? total * (1 - DISCOUNT) : total; }

    static void order(Scanner in) {
        double total = 0;
        int opt;
        printMenu();
        do {
            System.out.print("Alegeți poziția: ");
            opt = read(in);
            if (opt != 0 && itemPrice(opt) == 0) System.out.println("Opțiune inexistentă");
            total += itemPrice(opt);
        } while (opt != 0);
        System.out.printf("Total: %.2f lei%nDe plată: %.2f lei%n", total, applyDiscount(total));
    }

    static void printCostTable(double price) {
        for (int n = 1; n <= 5; n++) System.out.printf("%d porții: %.2f lei%n", n, price * n);
    }

    static boolean isOpen(int day, int hour) {
        return (day >= 1 && day <= 5 && hour >= 8 && hour < 16) || (day == 6 && hour >= 9 && hour < 13);
    }

    static void orderIfOpen(int day, int hour, Scanner in) {
        boolean open = isOpen(day, hour);
        System.out.println("Cantina este " + (open ? "deschisă" : "închisă") + " (ziua " + day + ", ora " + hour + "): comandă " + (open ? "acceptată" : "refuzată"));
        if (open) limitedOrder(in);
    }

    static double calcCost(double price, int portions) { return price * portions * (1 + VAT); }

    static double calcCost(double price, int portions, boolean student) { return price * portions * (student ? 1 - DISCOUNT : 1) * (1 + VAT); }

    static double calcCost(Product p, int portions) { return calcCost(p.getPrice(), portions); }

    static double limitedOrder(Scanner in) {
        double total = 0;
        for (int i = 0; i < MAX_ITEMS; i++) {
            System.out.print("Poziția " + (i + 1) + " din " + MAX_ITEMS + " (0 = gata): ");
            int opt = read(in);
            if (opt == 0) break;
            if (itemPrice(opt) == 0) { System.out.println("Opțiune inexistentă"); continue; }
            total += itemPrice(opt);
        }
        System.out.printf("Total (fără reducere): %.2f lei%n", total);
        return total;
    }

    static void receipt(double total) { System.out.printf("Bon nr. %d - total %.2f lei%n", ++receiptCount, total); }

    static int randomInt(int min, int max) { return min + (int) (Math.random() * (max - min + 1)); }

    static double applyLuck(double total, int n) {
        if (n == 7) total = Math.max(0, total - COMPOTE.getPrice());
        return Math.round(total * 100) / 100.0;
    }

    static double finishOrder(double total) {
        int n = randomInt(1, 10);
        System.out.println("Număr norocos: " + n);
        return applyLuck(total, n);
    }

    static void raisePrice(double price) { price *= 1.10; System.out.printf("  în interiorul metodei (double): %.2f%n", price); }

    static void raisePrice(Product p) { p.setPrice(p.getPrice() * 1.10); System.out.printf("  în interiorul metodei (Product): %.2f%n", p.getPrice()); }

    static int read(Scanner in) { int n = in.nextInt(); System.out.println(n); return n; }  // echo: input is simulated from a string

    static void title(String text) { System.out.println("\n=== " + text + " ==="); }

    static void demo() {
        title("Meniu cu do-while și switch (2, 2, 7, 3, 0)");
        menuLoop(new Scanner("2 2 7 3 0"));
        title("Restructurare în metode (2, 2, 7, 3, 0)");
        order(new Scanner("2 2 7 3 0"));
        System.out.println("itemPrice(9) = " + itemPrice(9));
        title("Tabelul costurilor pentru zeamă");
        printCostTable(SOUP.getPrice());
        title("Programul cantinei");
        for (int[] t : new int[][]{{3, 8}, {6, 12}, {3, 16}, {6, 13}, {7, 10}}) System.out.printf("isOpen(%d, %d) = %b%n", t[0], t[1], isOpen(t[0], t[1]));
        orderIfOpen(7, 10, new Scanner("1 0"));
        orderIfOpen(3, 8, new Scanner("1 0"));
        title("Supraîncărcarea metodei calcCost");
        System.out.printf("calcCost(46.00, 2)       = %.2f%n", calcCost(46.00, 2));
        System.out.printf("calcCost(46.00, 2, true) = %.2f%n", calcCost(46.00, 2, true));
        System.out.printf("calcCost(46, 2)          = %.2f%n", calcCost(46, 2));
        System.out.printf("calcCost(MASH, 2)        = %.2f%n", calcCost(MASH, 2));
        title("Comandă de maximum 5 poziții (1, 9, 2, 0)");
        limitedOrder(new Scanner("1 9 2 0"));
        title("Cinci comenzi „1”");
        limitedOrder(new Scanner("1 1 1 1 1"));
        title("Câmpuri statice");
        System.out.println("Product.getCount() = " + Product.getCount());
        receipt(70.50); receipt(122.50); receipt(24.50);
        title("Ziua norocoasă");
        int min = 10, max = 1, sevens = 0;
        for (int i = 0; i < 1000; i++) {
            int n = randomInt(1, 10);
            min = Math.min(min, n); max = Math.max(max, n);
            if (n == 7) sevens++;
        }
        System.out.println("din 1000 de apeluri: minim = " + min + ", maxim = " + max + ", apariții ale lui 7 = " + sevens + " (interval acceptat 70-130)");
        System.out.printf("applyLuck(58.50, 7) = %.2f%n", applyLuck(58.50, 7));
        System.out.printf("applyLuck(8.00, 7)  = %.2f (nu devine negativă)%n", applyLuck(8.00, 7));
        System.out.printf("applyLuck(58.50, 3) = %.2f%n", applyLuck(58.50, 3));
        System.out.printf("finishOrder(58.50) = %.2f%n", finishOrder(58.50));
        title("Transmiterea parametrilor");
        double price = 24.50;
        System.out.printf("Înainte: double price = %.2f, preț produs = %.2f%n", price, SOUP.getPrice());
        raisePrice(price);
        raisePrice(SOUP);
        System.out.printf("După:    double price = %.2f, preț produs = %.2f%n", price, SOUP.getPrice());
    }
}

class Product {
    private static int count = 0;
    private String name;
    private double price;

    Product(String name, double price) { this.name = name; this.price = price; count++; }
    static int getCount() { return count; }
    String getName() { return name; }
    double getPrice() { return price; }
    void setPrice(double price) { if (price > 0) this.price = price; else System.out.println("Preț invalid, se păstrează valoarea veche"); }
}