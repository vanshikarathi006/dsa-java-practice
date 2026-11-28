public class ReverseCounting {
    public static void main(String[] args) {
        System.out.println("Welcome to ReverseCounting");
        for(int i = 100; i >= 0; i--){
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Even numbers between 0 to 100 are: ");
        for(int i = 100; i >= 0; i -= 2){
                System.out.print(i + " ");
        }
        /*  for(int i = 100; i >= 0; i--){
               if(i % 2 == 0){
                  System.out.printl(i + " ");
                }
            } This takes more time
        */
    }
}
