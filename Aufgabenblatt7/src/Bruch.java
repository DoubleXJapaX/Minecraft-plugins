public class Bruch {
    int zaehler;
    int nenner;

    // Konstruktor
    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
        if (nenner == 0) {
            throw new IllegalArgumentException("Nenner darf nicht 0 sein");
        }
    }

    // Vergleichsfunktion
    public static int compare(Bruch b1, Bruch b2) {
        // Kreuzmultiplikation, um die Brüche zu vergleichen
        int linkeSeite = b1.zaehler * b2.nenner;
        int rechteSeite = b2.zaehler * b1.nenner;

        if (linkeSeite > rechteSeite) {
            return 1; // b1 > b2
        } else if (linkeSeite < rechteSeite) {
            return -1; // b1 < b2
        } else {
            return 0; // b1 == b2
        }
    }

    public static void main(String[] args) {
        Bruch b1 = new Bruch(1, 2);
        Bruch b2 = new Bruch(3, 4);

        int ergebnis = Bruch.compare(b1, b2);
        System.out.println(ergebnis); // Ausgabe: -1
    }
}
