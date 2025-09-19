public class SearchElement {
    public static void main(String[] args) {
        int[] arr = {5, 8, 12, 20, 7};
        int search = 12;
        boolean found = false;
         for (int num : arr) {
            if (num == search) {
                found = true;
                break;
            }}
        if (found) {
            System.out.println(search + " found in the array.");
        } else {
            System.out.println(search + " not found in the array."); } }}
