
import java.util.Scanner;

// Print all prime numbers less than N which are also Fibonacci numbers
public class q10 {

    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }

        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        while (a < n) {
            if (isPrime(a)) {
                System.out.print(a + " ");
            }

            int next = a + b;
            a = b;
            b = next;
        }

        sc.close();
    }
}
