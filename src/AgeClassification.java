import java.sql.SQLOutput;
import java.util.Scanner;

public class AgeClassification {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        if(age < 0 || age > 100){
            System.out.println("Invalid age");
        }
        if(age < 18){
            System.out.println("You are a Child");
        } else if (age >= 18 || age < 65) {
            System.out.println("You are a Adult");
        }else{
            System.out.println("You are a Senior Citizen");
        }
    }
}
