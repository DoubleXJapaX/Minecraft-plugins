import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Index {
    private HashMap<String, ArrayList<Integer>> index;

    public Index() {
        index = new HashMap<>();
    }

    public void wortHinzufuegen(String wort, int seite) {
        index.putIfAbsent(wort, new ArrayList<>());
        ArrayList<Integer> seiten = index.get(wort);
        if (!seiten.contains(seite)) {
            seiten.add(seite);
            Collections.sort(seiten);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (String wort : index.keySet()) {
            sb.append(wort).append(": ").append(index.get(wort)).append("\n");
        }
        return sb.toString();
    }

    public ArrayList<Integer> getAlleFundstellen(String wort) {
        ArrayList<Integer> seiten = index.get(wort);
        if (seiten == null) {
            return new ArrayList<>();
        } else {
            return new ArrayList<>(seiten);
        }
    }

    public int getErsteFundstelle(String wort) {
        ArrayList<Integer> seiten = index.get(wort);
        if (seiten == null || seiten.isEmpty()) return -1;
        return seiten.get(0);
    }

    public static void main(String[] args) {
        Index index = new Index();
        index.wortHinzufuegen("boolean", 1);
        index.wortHinzufuegen("boolean", 15);
        index.wortHinzufuegen("boolean", 3);
        index.wortHinzufuegen("boolean", 15);
        index.wortHinzufuegen("if", 45);
        index.wortHinzufuegen("if", 2);
        index.wortHinzufuegen("if", 10);
        index.wortHinzufuegen("if", 45);

        System.out.println("index:");
        System.out.println(index);

        ArrayList<Integer> seiten = index.getAlleFundstellen("boolean");
        System.out.println("seiten = " + seiten);

        int ersteStelle = index.getErsteFundstelle("if");
        System.out.println("ersteStelle = " + ersteStelle);
    }
}
