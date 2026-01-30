import java.util.Random;

public class printRandom {
    public static void printRandom(int n) {
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            int zufallszahl = random.nextInt(101);
            System.out.println(zufallszahl);
        }
    }

    public static void main(String[] args) {
        printRandom(10);
    }
}


