import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter first number");
        int a1 = scanner.nextInt();
        System.out.println("please enter the distance");
        int d = scanner.nextInt();
        System.out.println("please enter the number of numbers");
        int n = scanner.nextInt();
        System.out.print(a1+ ",");
        System.out.print(" ");
        for (int i = 0; i < n - 1; i++) {
            System.out.print((a1 += d) + ",");
            System.out.print(" ");
        }
    }
}
