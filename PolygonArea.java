import java.util.Scanner;
public class PolygonArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a side of the polygon: ");
        double n = sc.nextDouble();

        System.out.println("Enter the length of a side of the polygon: ");
        double s = sc.nextDouble();

        double area = (n * Math.pow(s, 2)) / (4 * Math.tan(Math.PI / n));

        System.out.println("The area of the polygon is: " + area);
    }
}