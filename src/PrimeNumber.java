import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        System.out.println("Enter a number: ");
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        //for(int i = 2; i<number; i++) //ye number-1 tak iterate hoga
        for(int i = 2; i*i <= number; i++) {       //ye under root tk hi check karega
            if(number % i == 0){
                System.out.println("Not a Prime Number");
                break;
            }
            else{
                System.out.println("Prime Number");
                break;
            }
        }
    }
}
