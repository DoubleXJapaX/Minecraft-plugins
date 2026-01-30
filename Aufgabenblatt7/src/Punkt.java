public class Punkt {
    private double x;
    private double y;

    public Punkt (double x, double y) {
        this.x = x;
        this.y = y;
    }
    public Punkt (Punkt p2) {
        this.x = p2.x;
        this.y = p2.y;
    }
    public void verschieben (double dx, double dy) {
        x += dx;
        y += dy;
    }
    public String toString () {
        return "("  + this.x + "|" + this.y + ")";
    }
}
