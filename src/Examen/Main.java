package Examen;

interface Platibil {
    double calculeazaPlata();
    String getNume();
}

abstract class Angajat implements Platibil {
    private static int numarAngajati = 0;
    static int counter = 0;
    private final String nume;
    protected double salariu;

    protected Angajat(String nume, double salariu) {
        this.nume = nume;
        this.salariu = salariu;
        numarAngajati++;
        if (salariu > 20000){
            counter++;
        }
    }

    public String getNume() { return nume; }

    public double getSalariu() { return salariu; }

    public void setSalariu(double salariu) {
        if (salariu < 0) {
            System.out.println("Salariu invalid (" + salariu + ") pentru " + nume + ", se pastreaza valoarea veche.");
            return;
        }
        this.salariu = salariu;
    }

    public static int getNumarAngajati() { return numarAngajati; }
    public static int getCounter(){return counter;}
    public abstract double calculeazaPlata();
}

class Programator extends Angajat {
    private static final double TARIF_ORA_SUPLIMENTARA = 150;
    private final int oreSuplimentare;

    public Programator(String nume, double salariu, int oreSuplimentare) {
        super(nume, salariu);
        this.oreSuplimentare = oreSuplimentare;
    }

    @Override
    public double calculeazaPlata() {
        return salariu + oreSuplimentare * TARIF_ORA_SUPLIMENTARA;
    }
}

class Manager extends Angajat {
    private final double bonus;

    public Manager(String nume, double salariu, double bonus) {
        super(nume, salariu);
        this.bonus = bonus;
    }

    @Override
    public double calculeazaPlata() {
        return salariu + bonus;
    }
}

class Factura implements Platibil {
    private final String furnizor;
    private final double suma;

    public Factura(String furnizor, double suma) {
        this.furnizor = furnizor;
        this.suma = suma;
    }

    public String getNume() { return furnizor; }

    @Override
    public double calculeazaPlata() { return suma; }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Firma TechMold ===");

        Programator ana = new Programator("Ana", 20000, 10);
        Programator vasile = new Programator("Vasile", 22000, 0);
        Manager ion = new Manager("Ion", 25000, 5000);
        Factura moldtelecom = new Factura("Moldtelecom", 1200);

        Platibil[] plati = { ana, ion, moldtelecom };

        double total = 0;
        for (Platibil p : plati) {
            double suma = p.calculeazaPlata();
            System.out.println(p.getNume() + ": " + suma);
            total += suma;
        }
        System.out.println("Total: " + total);

        ana.setSalariu(-100);
        System.out.println("Salariul Anei: " + ana.getSalariu());

        System.out.println("Numar angajati creati: " + Angajat.getNumarAngajati());
        System.out.println("Numar de angajati cu salariu peste 20000: "+ Angajat.getCounter());
    }
}