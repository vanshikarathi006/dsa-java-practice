public class ConstantArrayMultiplication{
    public static int[] multiplyBy10(int[] arr){
        int size = arr.length;
        int[] newArr = new int[size];
        for(int i=0; i<size; i++){
            int element = arr[i];
            int newElement = element*10;
            newArr[i] = newElement;
        }
        return newArr;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to array multiplier");
        int[] arr  = {2,5,7,9,3};
        int[] ans= multiplyBy10(arr);
        System.out.println("The new array is");
        for(int i : ans){
            System.out.println(i);
        }
    }
}
