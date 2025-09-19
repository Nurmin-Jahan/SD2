import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        int[] arr = {45, 12, 78, 34, 23};

        Arrays.sort(arr);

        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
