//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SwapTwoNumbers {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        System.out.println("Before swapping ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("After swapping ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
}