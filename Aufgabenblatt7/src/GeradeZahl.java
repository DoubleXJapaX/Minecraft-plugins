public class GeradeZahl {
    private int z;

    public GeradeZahl(int z) {
        if (z % 2 != 0) {
            z = z + 1;
        }
        this.z = z;
    }

    public GeradeZahl(GeradeZahl z2) {
        this.z = z2.z;
    }

    @Override
    public String toString() {
        return String.valueOf((z));
    }

    public GeradeZahl getNachfolger() {
        return new GeradeZahl(this.z + 2);
    }

    public GeradeZahl getSum(GeradeZahl g2) {
        return new GeradeZahl(this.z + g2.z);
    }
}
