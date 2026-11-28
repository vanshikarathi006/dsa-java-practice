import java.util.Scanner;

public class NaturalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number till which you want to calculate the sum: ");
        long n = sc.nextLong();
        long sum = (n * (n + 1)) / 2;

        System.out.println("The sum is: " + sum);

        /*     for(int i = 1 ; i <= n ; i++){
                   sum += i;
               }

         */
    }
}

