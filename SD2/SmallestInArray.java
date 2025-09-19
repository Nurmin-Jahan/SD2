public class SmallestInArray {
    public static void main(String[] args) {
        int[] arr = {10, 25, 7, 99, 34};
        int min = arr[0];
         for (int num : arr) {
            if (num < min) {
                min = num; } }
        System.out.println("Smallest number: " + min); }}
