public class Domino {

    private int seite1;
    private int seite2;

    public Domino(int x, int y) {
        if (x < 0 || x > 6 || y < 0 || y > 6) {
            throw new NumberFormatException("Dominostein-Werte müssen 0 bis 6 sein");
        }
        this.seite1 = x;
        this.seite2 = y;
    }

    public Domino(Domino d2) {
        this.seite1 = d2.seite1;
        this.seite2 = d2.seite2;
    }

    public String toString() {
        return "[" + seite1 + "|" + seite2 + "]";
    }

    public void dreheUm() {
        int temp = seite1;
        seite1 = seite2;
        seite2 = temp;
    }

    public int[] getValues(){
        return new int[] {seite1, seite2};
    }
}
