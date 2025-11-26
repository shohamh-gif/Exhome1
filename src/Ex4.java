import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N;
        do {
            System.out.println("please enter a positive number");
            N = scanner.nextInt();
        } while (N <= 1);
        System.out.println(2);
        int count = 0;
        while (count < N) {
            boolean isPrime = true;
        }
        for (int i = 3; i <= N; i++) {
            boolean isNotPrime = false;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isNotPrime = true;
                    break;
                }
                if (isNotPrime) {
                    continue;
                } else {
                    System.out.println(i);
                    count++;
                }
            }
        }
    }
}