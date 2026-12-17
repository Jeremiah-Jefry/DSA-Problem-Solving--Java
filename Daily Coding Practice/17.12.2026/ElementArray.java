import java.util.Scanner;

public class ElementArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.print("\nEnter the target value to search: ");
        int target = scanner.nextInt();

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (numbers[i] == target) {
                System.out.println("Index (0-based): " + i);
                System.out.println("Position (1-based): " + (i + 1));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println(target + " was not found in the array.");
        }

        scanner.close();
    }
}
