import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter how many prime numbers to print: ");
        int n = scanner.nextInt();

        int count = 0;
        int num = 2;
        System.out.print("First " + n + " prime numbers: ");

        while (count < n) {
            boolean isPrime = true;

            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
                count++;
            }

            num++;
        }

        scanner.close();
    }
}
