import java.util.Arrays;

public class MERGER {
    public static void main(String[] args) {
        int[] arr1 = { 5, 2, 8, 1 };
        int[] arr2 = { 7, 3, 6, 4 };

        matchSortedArrays(arr1, arr2);
    }

    public static void matchSortedArrays(int[] arr1, int[] arr2) {
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        System.out.println("Matched pairs in sorted order:");
        for (int i = 0; i < Math.min(arr1.length, arr2.length); i++) {
            System.out.println(arr1[i] + " - " + arr2[i]);
        }
    }
}