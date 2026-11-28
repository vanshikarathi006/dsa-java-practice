import java.util.Arrays;

public class RotateMatrix {
    public static void main(String[] args) {
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9},{10,11,12}};
        int[][] result = new int[matrix[0].length][matrix.length];
        System.out.println("Original matrix:" + Arrays.deepToString(matrix));
        result = rotate90(matrix);
        System.out.println("Rotated matrix:" + Arrays.deepToString(result));
    }
    public static int[][] rotate90 (int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] ans = new int[n][m];
//        transpose the matrix
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                ans[j][i] = matrix[i][j];
            }
        }
        System.out.println("Transposed matrix:" + Arrays.deepToString(ans));
//        reverse the row
        for(int i = 0; i < n; i++) {
            int low = 0;
            int high = m - 1;
            while (low < high) {
                int temp = ans[i][low];
                ans[i][low] = ans[i][high];
                ans[i][high] = temp;
                low++;
                high--;
            }
        }
        return ans;
    }
}
