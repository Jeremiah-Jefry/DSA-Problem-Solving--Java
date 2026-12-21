import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {
    public static void main(StringDemo[] args) {
        int[][] matrix = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 }
        };

        List<Integer> result = spiralOrder(matrix);
        System.out.println("Spiral Order: " + result);

    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> spiral = new ArrayList<>();
        if (matrix == null || matrix.length == 0)
            return spiral;

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            for (int col = left; col <= right; col++) {
                spiral.add(matrix[top][col]);
            }
            top++;

            for (int row = top; row <= bottom; row++) {
                spiral.add(matrix[row][right]);
            }
            right--;

            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    spiral.add(matrix[bottom][col]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    spiral.add(matrix[row][left]);
                }
                left++;
            }
        }

        return spiral;
    }
}
