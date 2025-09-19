public class LargestInArray {
    public static void main(String[] args) {
        int[] arr = {10, 25, 7, 99, 34};
        int max = arr[0];

        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("Largest number: " + max);
    }
}