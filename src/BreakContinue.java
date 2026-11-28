//Print all  numbers from 1 to 100 and skip the number which is divisible by 3 and 5 and break the loop when 75 comes
public class BreakContinue {
    public static void main(String[] args) {
        for(int i = 1; i <= 100; i++){
            if(i % 3 == 0 && i % 5 == 0) {
                continue;
            }
            if(i >= 75){  // 75 is checked in above condition
                break;
            }
            System.out.print(i + " ");
        }
    }
}
