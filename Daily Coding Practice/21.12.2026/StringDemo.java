import java.util.Scanner;

public class StringDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter String 1 (Literal): ");
        String s1 = scanner.nextLine().intern();

        System.out.print("Enter String 2 (Literal): ");
        String s2 = scanner.nextLine().intern();

        System.out.print("Enter String 3 (Object): ");
        String s3 = new String(scanner.nextLine());

        System.out.print("Enter String 4 (Object): ");
        String s4 = new String(scanner.nextLine());

        System.out.println("\n--- Using == (Memory Reference) ---");
        System.out.println("String 1 == String 2 : " + (s1 == s2));
        System.out.println("String 1 == String 3 : " + (s1 == s3));
        System.out.println("String 3 == String 4 : " + (s3 == s4));

        System.out.println("\n--- Using .equals() (Text Content) ---");
        System.out.println("String 1 .equals String 2 : " + s1.equals(s2));
        System.out.println("String 1 .equals String 3 : " + s1.equals(s3));
        System.out.println("String 3 .equals String 4 : " + s3.equals(s4));

        scanner.close();
    }
}
