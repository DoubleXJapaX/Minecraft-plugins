import java.util.Scanner;

public class getLine{

    public static String getLine() {
        Scanner sc = new Scanner(System.in);
        String eingabe = sc.nextLine();
        return eingabe;
    }

    public static void main(String[] args) {
        System.out.println("Bitte eine Zeile eingeben:");
        String text = getLine();
        System.out.println("Eingegeben wurde: " + text);
    }
}
