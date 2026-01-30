import java.awt.Point;

public class isNearer{

    public static boolean isNearer(Point p1, Point p2, Point p3) {
        double distP2 = p1.distance(p2);
        double distP3 = p1.distance(p3);

        return distP2 < distP3;
    }

    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(2, 2);
        Point p3 = new Point(5, 5);

        boolean result = isNearer(p1, p2, p3);
        System.out.println("Liegt p2 näher an p1 als p3? " + result);
    }
}
