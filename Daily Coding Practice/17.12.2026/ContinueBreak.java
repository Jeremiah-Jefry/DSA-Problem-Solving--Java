public class ContinueBreak {
    public static void main(String[] args) {
        System.out.println("Printing even numbers from 1 to 10 (stopping if number > 7):");

        for (int i = 1; i <= 10; i++) {

            if (i > 7) {
                System.out.println("\nReached limit (> 12). Stopping loop.");
                break;
            }

            if (i % 2 != 0) {
                continue;
            }

            System.out.print(i + " ");
        }
    }
}
