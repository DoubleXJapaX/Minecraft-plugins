import java.awt.Color;

public class printRGB {

    public static void printRGB(Color c) {
        System.out.println(
                "Rot: " + c.getRed() +
                        ", Gruen: " + c.getGreen() +
                        ", Blau: " + c.getBlue()
        );
    }

    public static void main(String[] args) {
        printRGB(Color.CYAN);
        printRGB(Color.MAGENTA);
        printRGB(Color.ORANGE);
        printRGB(Color.PINK);
    }
}
