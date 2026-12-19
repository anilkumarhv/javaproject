package ArraysProblems;

import java.util.Arrays;

public class RemoveDuplicatesFromArray {


    public static void main(String[] args) {
        int[] arr = {3, 1, 2, 3, 2, 4};
        int[] len = removeDuplicates(arr);
        for (int i = 0; i < len.length; i++) {
            System.out.print(len[i] + " ");
        }
    }

    private static int[] removeDuplicates(int[] arr) {
        if (arr == null || arr.length == 0) return new int[0];

        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;
            for (int k = 0; k < j; k++) {
                if (arr[i] == arr[k]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                arr[j++] = arr[i];
            }
        }

        return Arrays.copyOf(arr, j);
    }
}
