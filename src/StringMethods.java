import java.util.Scanner;
import java.util.Arrays;

public class StringMethods {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string: ");

//        input.nextLine() reads complete line while input.next() reads only one word
        String str = input.nextLine();

//        .length() is used to calculate the length of the string
        System.out.println("The length of the string is: " + str.length());

        char ch;
        for(int i = 0; i < str.length(); i++){
            ch = str.charAt(i);
            System.out.println("Character at " + i+ " is : " + ch);
        }
        String s = "Java is a easy language";
        System.out.println("The string is: " + s);

//        .split() is used to separate the words of the string
        System.out.println("The words are: " + Arrays.toString( s.split(" ")));

//        .replace() is used to exchange a character with another value
        System.out.println("The replaced string is: " + s.replace(" ", " * "));

        input.close();
    }
}
