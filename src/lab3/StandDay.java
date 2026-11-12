package lab3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class StandDay {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        System.out.println("Parametri personali: N = " + Config.N + ", produse minime = " + Config.MIN_PRODUCTS + ", reducere combo = "
                + Config.COMBO_DISCOUNT + "%, cadou la fiecare al " + Config.GIFT_EVERY + "-lea bon");
        List<Product> stand = makeProducts();
        testProduct(stand); printPrices(stand); testOrder(stand); testMenus(stand); testCombo(stand); runDay();
    }

    static List<Product> makeProducts() {
        return Arrays.<Product>asList(
                new Pie("Plăcintă cu brânză", 24.00, 6, Dough.PUFF), new Pie("Plăcintă cu cartofi", 20.00, 6, Dough.THIN),
                new Pie("Plăcintă cu mere", 18.00, 5, Dough.YEAST), new Drink("Limonadă", 12.00, 8, 400), new Drink("Kefir", 9.00, 8, 250),
                new HotDrink("Cafea cu lapte", 14.00, 8, 300, true), new HotDrink("Ceai de fructe", 10.00, 8, 400, false),
                new Dessert("Gogoașă cu cremă", 11.00, 3, true), new Dessert("Rulou cu mac", 15.00, 2, false));
    }

    static void title(String text) { System.out.println("\n=== " + text + " ==="); }

    static Order order(Object... items) {  // pairs: product, quantity
        Order o = new Order();
        for (int i = 0; i < items.length; i += 2) o.add((Product) items[i], (Integer) items[i + 1]);
        return o;
    }

    static ComboMenu combo(String name, Product... parts) {
        ComboMenu m = new ComboMenu(name);
        for (Product p : parts) m.addPart(p);
        return m;
    }

    static void tryProduct(String name, double price) {
        try { new Product(name, price, 5); }
        catch (IllegalArgumentException e) { System.out.println("new Product(\"" + name + "\", " + price + ", 5) -> IllegalArgumentException: " + e.getMessage()); }
    }

    static void testProduct(List<Product> stand) {
        title("Superclasa Product");
        tryProduct("", 10);
        tryProduct("Test", -5);
        Product third = stand.get(2);
        System.out.println("Al treilea produs creat are id " + third.getId() + ": " + third.getName());
        System.out.println("equals (aceeași denumire, alt obiect): " + new Product("PLĂCINTĂ CU MERE", 5).equals(third));
    }

    static void printPrices(List<Product> stand) {
        title("Ierarhia de clase (preț de bază / preț final)");
        for (Product p : stand) System.out.printf("%-62s bază %6.2f | final %6.2f%n", p, p.getPrice(), p.finalPrice());
    }

    static void testOrder(List<Product> stand) {
        title("Compoziția (Order) și BigDecimal");
        Product potato = stand.get(1), roll = stand.get(8);
        Order o1 = order(potato, 1, potato, 2);
        System.out.println("Același produs adăugat de două ori -> linii în comandă: " + o1.getLines().size()
                + ", cantitate: " + o1.getLines().get(0).getQty() + ", stoc rămas: " + potato.getStock());
        int before = roll.getStock();
        order(roll, 5);
        System.out.println("Stoc înainte: " + before + ", după comanda refuzată: " + roll.getStock());
        System.out.println("Comanda 1: subtotal " + o1.linesTotal() + " lei, reducere " + o1.pieDiscount() + " lei, total " + o1.total() + " lei");
        double s = 0;
        BigDecimal b = BigDecimal.ZERO;
        for (int i = 0; i < 10; i++) { s += 0.10; b = b.add(new BigDecimal("0.10")); }
        System.out.println("\nExperiment double / BigDecimal:\ndouble:     " + s + "\nBigDecimal: " + b);
        System.out.println("new BigDecimal(0.10)   = " + new BigDecimal(0.10) + "\nnew BigDecimal(\"0.10\") = " + new BigDecimal("0.10"));
    }

    static void testMenus(List<Product> stand) {
        title("Agregarea (Menu)");
        Product cheese = stand.get(0), apple = stand.get(2), coffee = stand.get(5), donut = stand.get(7);
        Menu morningMenu = new Menu("Meniul dimineții"), dayMenu = new Menu("Meniul zilei");
        for (Product p : new Product[]{coffee, donut, apple}) morningMenu.addProduct(p);
        dayMenu.addProduct(cheese);
        dayMenu.addProduct(coffee);
        System.out.println("(1) Același obiect (" + coffee.getName() + ") se află în ambele meniuri:");
        morningMenu.show(); dayMenu.show();
        System.out.println("(2) După coffee.setPrice(16.00) (era 14.00), modificarea se vede în ambele meniuri:");
        coffee.setPrice(16.00);
        morningMenu.show(); dayMenu.show();
        System.out.println("(3) După morningMenu = null:");
        morningMenu = null;
        System.out.println("  morningMenu == null: " + (morningMenu == null) + "\n  produsul există în continuare: " + coffee);
        boolean ok = new Order().add(coffee, 1);
        System.out.println("  produsul poate fi comandat: " + ok + ", stoc rămas: " + coffee.getStock());
    }

    static void testCombo(List<Product> stand) {
        title("Meniul combo");
        Product cheese = stand.get(0), tea = stand.get(6), roll = stand.get(8);
        ComboMenu c = combo("Combo Brânză + Ceai", cheese, tea), sweet = combo("Combo Dulce", roll, tea);
        System.out.println(c);
        for (Product p : new Product[]{cheese, tea}) System.out.printf("  %s: %.2f lei%n", p.getName(), p.finalPrice());
        System.out.printf("  suma componentelor: %.2f lei, reducere %d%%, preț final combo: %.2f lei%n",
                cheese.finalPrice() + tea.finalPrice(), Config.COMBO_DISCOUNT, c.finalPrice());
        System.out.println("  stoc combo (minimul componentelor): " + c.getStock());
        Order o = order(roll, 2);
        System.out.println("Stocul produsului „" + roll.getName() + "” a ajuns la " + roll.getStock());
        o.add(sweet, 1);
    }

    static void runDay() {
        title("O zi la stand (include bonul și regula proprie)");
        List<Product> p = new ArrayList<>(makeProducts());
        Product cheese = p.get(0), potato = p.get(1), apple = p.get(2), lemonade = p.get(3), kefir = p.get(4);
        Product coffee = p.get(5), tea = p.get(6), donut = p.get(7), roll = p.get(8);
        ComboMenu comboCheese = combo("Combo Brânză + Cafea", cheese, coffee), comboSweet = combo("Combo Dulce", roll, tea);
        p.add(comboCheese);
        p.add(comboSweet);
        Menu menu = new Menu("Meniul zilei");
        for (Product x : p) menu.addProduct(x);
        menu.show();
        List<Receipt> receipts = new ArrayList<>();
        System.out.println("\n--- Comanda 1: regula NU se activează (2 plăcinte) ---");
        issueReceipt(order(cheese, 2, coffee, 1), receipts);
        System.out.println("\n--- Comanda 2: regula „Trei pe masă” SE ACTIVEAZĂ (3 plăcinte) ---");
        issueReceipt(order(potato, 3, kefir, 1), receipts);
        System.out.println("\n--- Comanda 3: meniu combo ---");
        issueReceipt(order(comboCheese, 1, donut, 1), receipts);
        System.out.println("\n--- Comanda 4: refuzată parțial din cauza stocului (bonul nr. " + Config.GIFT_EVERY + " are cadou) ---");
        issueReceipt(order(roll, 3, tea, 1, roll, 2), receipts);
        System.out.println("\n--- Comanda 5: combo refuzat (o componentă epuizată) ---");
        issueReceipt(order(comboSweet, 1, apple, 1, lemonade, 1), receipts);
        closeDay(receipts, p.subList(0, 9));
    }

    static void issueReceipt(Order order, List<Receipt> receipts) {
        if (order.isEmpty()) { System.out.println("Comandă goală: nu se emite bon"); return; }
        Receipt r = new Receipt(order);
        receipts.add(r);
        r.print();
    }

    static void closeDay(List<Receipt> receipts, List<Product> products) {
        title("ÎNCHIDEREA ZILEI");
        BigDecimal revenue = BigDecimal.ZERO;
        Map<Product, Integer> sold = new LinkedHashMap<>();
        for (Receipt r : receipts) {
            revenue = revenue.add(r.total());
            for (OrderLine l : r.getOrder().getLines()) sold.merge(l.getProduct(), l.getQty(), Integer::sum);
        }
        Map.Entry<Product, Integer> top = null;
        for (Map.Entry<Product, Integer> e : sold.entrySet()) if (top == null || e.getValue() > top.getValue()) top = e;
        System.out.println("Număr de bonuri: " + receipts.size() + "\nÎncasări totale: " + revenue + " lei");
        System.out.println("Cel mai vândut produs: " + top.getKey().getName() + " (" + top.getValue() + " buc.)\nStoc rămas:");
        for (Product p : products) System.out.printf("  %-22s %d%n", p.getName(), p.getStock());
    }
}

class Config { static final int N = 1, MIN_PRODUCTS = 6 + N % 3, COMBO_DISCOUNT = 10 + N % 6, GIFT_EVERY = 3 + N % 4; }

enum Dough {
    THIN("subțire", 1.00), YEAST("de drojdie", 1.10), PUFF("foietaj", 1.15);
    final String label;
    final double factor;
    Dough(String label, double factor) { this.label = label; this.factor = factor; }
}

class Product {
    private static int counter = 0;
    private final int id;
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price) { this(name, price, 10); }

    public Product(String name, double price, int stock) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Denumirea nu poate fi goală");
        if (price < 0 || stock < 0) throw new IllegalArgumentException("Prețul și stocul nu pot fi negative");
        this.id = ++counter; this.name = name.trim(); this.price = price; this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { if (price < 0) throw new IllegalArgumentException("Prețul nu poate fi negativ"); this.price = price; }
    public int getStock() { return stock; }
    public boolean hasStock(int qty) { return stock >= qty; }
    public void takeStock(int qty) { stock -= qty; }
    public double finalPrice() { return price; }
    protected static double round2(double v) { return Math.round(v * 100) / 100.0; }

    @Override
    public String toString() { return String.format("#%d %s (%.2f lei)", id, name, price); }

    @Override
    public boolean equals(Object o) { return o instanceof Product && name.equalsIgnoreCase(((Product) o).name); }

    @Override
    public int hashCode() { return Objects.hash(name.toLowerCase()); }
}

class Pie extends Product {
    private final Dough dough;
    public Pie(String name, double price, int stock, Dough dough) { super(name, price, stock); this.dough = dough; }

    @Override
    public double finalPrice() { return round2(super.finalPrice() * dough.factor); }

    @Override
    public String toString() { return super.toString() + " [aluat " + dough.label + "]"; }
}

class Drink extends Product {
    private final int ml;
    public Drink(String name, double price, int stock, int ml) { super(name, price, stock); this.ml = ml; }

    @Override
    public double finalPrice() { return round2(super.finalPrice() * ml / 250); }  // base price is for 250 ml

    @Override
    public String toString() { return super.toString() + " [" + ml + " ml]"; }
}

class HotDrink extends Drink {
    private final boolean milk;
    public HotDrink(String name, double price, int stock, int ml, boolean milk) { super(name, price, stock, ml); this.milk = milk; }

    @Override
    public double finalPrice() { return round2(super.finalPrice() + (milk ? 3.00 : 0)); }

    @Override
    public String toString() { return super.toString() + (milk ? " [cu lapte]" : " [fără lapte]"); }
}

class Dessert extends Product {
    private final boolean glaze;
    public Dessert(String name, double price, int stock, boolean glaze) { super(name, price, stock); this.glaze = glaze; }

    @Override
    public double finalPrice() { return round2(super.finalPrice() + (glaze ? 2.00 : 0)); }

    @Override
    public String toString() { return super.toString() + (glaze ? " [cu glazură]" : " [fără glazură]"); }
}

class ComboMenu extends Product {
    private final List<Product> parts = new ArrayList<>();
    public ComboMenu(String name) { super(name, 0, 0); }
    public void addPart(Product p) { parts.add(p); }

    @Override
    public double finalPrice() {
        double sum = 0;
        for (Product p : parts) sum += p.finalPrice();
        return round2(sum * (100 - Config.COMBO_DISCOUNT) / 100.0);
    }

    @Override
    public int getStock() {
        int min = parts.isEmpty() ? 0 : Integer.MAX_VALUE;
        for (Product p : parts) min = Math.min(min, p.getStock());
        return min;
    }

    @Override
    public boolean hasStock(int qty) {
        for (Product p : parts) if (!p.hasStock(qty)) return false;
        return !parts.isEmpty();
    }

    @Override
    public void takeStock(int qty) { for (Product p : parts) p.takeStock(qty); }

    @Override
    public String toString() {
        StringBuilder names = new StringBuilder();
        for (Product p : parts) names.append(names.length() > 0 ? " + " : "").append(p.getName());
        return "#" + getId() + " " + getName() + " [combo: " + names + ", -" + Config.COMBO_DISCOUNT + "%]";
    }
}

class OrderLine {
    private final Product product;
    private int qty;
    OrderLine(Product product, int qty) { this.product = product; this.qty = qty; }  // not public: only Order creates lines
    public Product getProduct() { return product; }
    public int getQty() { return qty; }
    void add(int n) { qty += n; }

    public BigDecimal subtotal() {
        return BigDecimal.valueOf(product.finalPrice()).multiply(BigDecimal.valueOf(qty)).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() { return String.format("%d x %-24s @ %6.2f = %7.2f", qty, product.getName(), product.finalPrice(), subtotal()); }
}

class Order {
    static final int PIE_MIN = 3;
    static final BigDecimal PIE_DISCOUNT = new BigDecimal("0.10");
    private final List<OrderLine> lines = new ArrayList<>();

    public boolean add(Product p, int qty) {
        if (qty <= 0 || !p.hasStock(qty)) {
            System.out.println("Refuzat: stoc insuficient pentru " + p.getName() + " (cerut " + qty + ", disponibil " + p.getStock() + ")");
            return false;
        }
        OrderLine line = findLine(p);
        if (line != null) line.add(qty); else lines.add(new OrderLine(p, qty));
        p.takeStock(qty);
        return true;
    }

    private OrderLine findLine(Product p) {
        for (OrderLine l : lines) if (l.getProduct().equals(p)) return l;
        return null;
    }

    public List<OrderLine> getLines() { return Collections.unmodifiableList(lines); }
    public boolean isEmpty() { return lines.isEmpty(); }

    public BigDecimal linesTotal() {
        BigDecimal sum = BigDecimal.ZERO;
        for (OrderLine l : lines) sum = sum.add(l.subtotal());
        return sum.setScale(2, RoundingMode.HALF_UP);
    }

    /** For fun: daca 3 pie-uri sunt pe masa reducere 10% */
    public BigDecimal pieDiscount() {
        int pies = 0;
        BigDecimal sum = BigDecimal.ZERO;
        for (OrderLine l : lines) if (l.getProduct() instanceof Pie) { pies += l.getQty(); sum = sum.add(l.subtotal()); }
        return pies < PIE_MIN ? BigDecimal.ZERO.setScale(2) : sum.multiply(PIE_DISCOUNT).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal total() { return linesTotal().subtract(pieDiscount()); }
}

class Receipt {
    private static int counter = 0;
    private final int number;
    private final Order order;  // aggregation: the order is created outside the receipt
    public Receipt(Order order) { this.number = ++counter; this.order = order; }
    public Order getOrder() { return order; }
    public boolean hasGift() { return number % Config.GIFT_EVERY == 0; }
    public BigDecimal total() { return order.total(); }

    public void print() {
        System.out.println("---------------- BON NR. " + number + " ----------------");
        for (OrderLine l : order.getLines()) System.out.println(l);
        System.out.printf("%-42s %8.2f lei%n", "Subtotal:", order.linesTotal());
        System.out.printf("%-42s %8.2f lei%n", "Reducere „Trei pe masă” (-10% plăcinte):", order.pieDiscount().negate());
        System.out.printf("%-42s %8.2f lei%n", "TOTAL:", order.total());
        if (hasGift()) System.out.println("*** Cadou (bonul nr. " + number + "): o mini-plăcintă cu mere ***");
        System.out.println("---------------------------------------------");
    }
}

class Menu {
    private final String name;
    private final List<Product> products = new ArrayList<>();  // aggregation: products come from outside
    public Menu(String name) { this.name = name; }
    public void addProduct(Product p) { products.add(p); }

    public void show() {
        System.out.println(name + ":");
        for (Product p : products) System.out.printf("  - %-22s %6.2f lei%n", p.getName(), p.finalPrice());
    }
}