import java.util.Scanner;

public class PascalTriangleElementFinding {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int r = input.nextInt();
        r = r - 1;
        System.out.println("Enter the number of columns: ");
        int c = input.nextInt();
        c = c - 1;
        long result = 1;
        for(int  i = 0; i < c; i++){
            result = result * (r - i);
            result = result / (i + 1);
        }
        System.out.println(result);
    }
}
