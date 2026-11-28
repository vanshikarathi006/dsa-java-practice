public class AverageArray {
    public static double getAverage(int[] arr) {
        double sum = 0;
        for (int i : arr) {
            sum += i;
        }
        int size = arr.length;
        return sum / size;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to average calculator");
        int[] arr = {2, 4, 1, 3};
        System.out.println(getAverage(arr));
    }
}