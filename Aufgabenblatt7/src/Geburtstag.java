public class Geburtstag {

    private int monat;
    private int tag;

    private static final int[] TAGE_IM_MONAT = {
            0,  // Platzhalter für Index 0
            31, // Januar
            29, // Februar
            31, // März
            30, // April
            31, // Mai
            30, // Juni
            31, // Juli
            31, // August
            30, // September
            31, // Oktober
            30, // November
            31  // Dezember
    };

    private static final String[] MONATSNAMEN = {
            "",
            "Januar", "Februar", "März", "April", "Mai", "Juni",
            "Juli", "August", "September", "Oktober", "November", "Dezember"
    };

    public Geburtstag(int monat, int tag) {
        if (monat < 1 || monat > 12) {
            throw new ArithmeticException("Ungültiger Monat");
        }
        if (tag < 1 || tag > TAGE_IM_MONAT[monat]) {
            throw new ArithmeticException("Tag existiert nicht");
        }
        this.monat = monat;
        this.tag = tag;
    }

    public Geburtstag(Geburtstag g2) {
        this.monat = g2.monat;
        this.tag = g2.tag;
    }

    @Override
    public String toString() {
        return tag + "." + monat;
    }

    public boolean equals(Geburtstag d2) {
        return this.monat == d2.monat && this.tag == d2.tag;
    }
}