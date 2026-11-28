public class TwoD_Array {
    public static void main(String[] args) {
        int[][] arr = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("2-D Array is using for loop is : ");
        for(int j = 0; j < arr.length; j++){
            for(int k = 0; k < arr[j].length; k++){
                System.out.print(arr[j][k] + " ");
            }
            System.out.println("\n");
        }
        System.out.println("\n");
        System.out.println("2-D Array using for-each is : ");
        for(int row :  arr[0]){
            for(int col : arr[1]){
                System.out.print(col + " ");
            }
            System.out.println("\n");
        }
    }
}
