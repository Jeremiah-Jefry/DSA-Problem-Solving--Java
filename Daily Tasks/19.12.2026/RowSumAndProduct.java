import java.util.Scanner;

public class RowSumAndProduct {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("\nEnter the elements of the " + rows + "x" + cols + " matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nRow-wise Sum and Product:");
        for (int i = 0; i < rows; i++) {
            int rowSum = 0;
            long rowProduct = 1;

            for (int j = 0; j < cols; j++) {
                rowSum += matrix[i][j];
                rowProduct *= matrix[i][j];
            }

            System.out.println("Row " + (i + 1) + " -> Sum: " + rowSum + ", Product: " + rowProduct);
        }

        scanner.close();
    }
}
