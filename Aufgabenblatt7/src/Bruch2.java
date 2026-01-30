public class Bruch2 {

    static class Bruch {
        private int zaehler;
        private int nenner;

        public Bruch(int z, int n) {
            zaehler = z;
            nenner = n;
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Bruch)) return false;
            Bruch other = (Bruch) obj;
            return this.zaehler * other.nenner == other.zaehler * this.nenner;
        }

        public Bruch clone() {
            return new Bruch(zaehler, nenner);
        }
    }

    public static void teste(Bruch b1, Bruch b2) {
        if (b1 == b2) {
            System.out.println("Alias");
        } else if (b1.equals(b2)) {
            System.out.println("Klon");
        } else {
            System.out.println("verschieden");
        }
    }

    public static void main(String[] args) {
        Bruch a = new Bruch(1, 2);
        Bruch b = a;
        teste(a, b);

        Bruch c = new Bruch(1, 2);
        Bruch d = c.clone();
        teste(c, d);

        Bruch e = new Bruch(1, 2);
        Bruch f = new Bruch(2, 3);
        teste(e, f);
    }
}
