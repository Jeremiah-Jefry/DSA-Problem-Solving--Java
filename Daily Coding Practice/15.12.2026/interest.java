import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal Amount: ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double r = sc.nextDouble();

        System.out.print("Enter Time: ");
        double n = sc.nextDouble();

        double si = (p * n * r) / 100;

        System.out.println("Simple Interest = " + si);

        sc.close();
    }
}