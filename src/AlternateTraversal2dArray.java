public class AlternateTraversal2dArray {
    public static void main(String[] args) {
        int[][] arr = new int[][]{
                {1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}
        };
        boolean left = true;
        for(int i = 0; i < arr.length; i++){
            if(left){
                for(int j = 0; j < arr[0].length; j++){
                    System.out.print(arr[i][j] + " ");
                }
            }else{
                for(int j = arr[0].length-1; j >= 0; j--){
                    System.out.print(arr[i][j] + " ");
                }
            }
            left = !left;
            System.out.println();
        }
    }
}
