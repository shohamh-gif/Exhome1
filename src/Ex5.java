import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("please enter a number");
        int number = scanner.nextInt();
        int a1 = 0;
        int a2 = 1;
        int a3 = a1 + a2;
        while (a3 <= number) {

            if (a3 == number) {
                System.out.println(number);

            }
        }
    }
}
