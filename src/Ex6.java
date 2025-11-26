import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number;
        do {
            System.out.println("please enter odd positive number");
            number = scanner.nextInt();
        } while (number % 2 == 0 || number < 3);
        for (int i = 1; i <= number; i += 2) {
            int space = (number - i) / 2;
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            System.out.print("*");
            for (int k = 1; k < i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = number - 2; i >= 1; i -= 2) {
            int space = (number - i) / 2;
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}