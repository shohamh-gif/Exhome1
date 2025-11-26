import java.util.Scanner;

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter number a");
        int a = scanner.nextInt();
        System.out.println("enter number b");
        int b = scanner.nextInt();
        System.out.println("enter number c");
        int c = scanner.nextInt();
        double p = Math.pow(b, 2);
        double delta = (p - (4 * a * c));
        double s = Math.sqrt(delta);
        double m = b * -1;
        double x1 = (m + s) / 2 * a;
        double x2 = (m - s) / 2 * a;
        if (delta > 0) {
            System.out.println("two solutions");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        } else if (delta == 0) {
            System.out.println("one solution");
            System.out.println(m / (2 * a));
        } else {
            System.out.println("no solution");
        }
    }
}