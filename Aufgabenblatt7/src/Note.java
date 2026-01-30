public class Note {

    private double note;

    public Note(double n) {
        if (!istGueltig(n)) {
            throw new NumberFormatException("Ungültige Note");
        }
        this.note = n;
    }

    public Note(Note n2) {
        this.note = n2.note;
    }

    @Override
    public String toString() {
        return String.format("%.1f", note);
    }

    public boolean hatBestanden() {
        return note <= 4.0;
    }

    private boolean istGueltig(double n) {
        double[] gueltigeNoten = {
                1.0, 1.3, 1.7,
                2.0, 2.3, 2.7,
                3.0, 3.3, 3.7,
                4.0, 5.0
        };

        for (double g : gueltigeNoten) {
            if (g == n) {
                return true;
            }
        }
        return false;
    }
}
