import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Stack;

public class Solution {

    public static void main(String[] args) {
        // i want to create a Resizable array list in java 8 similar like arraylist
        ResizableArrayList<Integer> resizableArrayList = new ResizableArrayList<>();
        resizableArrayList.add(10);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);
        resizableArrayList.add(20);

        System.out.println(resizableArrayList.get(0));
        System.out.println(resizableArrayList.size());

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(20);
        list.add(20);
        list.add(20);
        list.add(20);
        list.stream().filter(e -> e.equals(20))
                .forEach(e -> {
                    System.out.println("Element: " + e);
                });

        //
        int[] A1 = {1, 2, 3};
        int[] B1 = {3, 1, 2};
        System.out.println("A: {1, 2, 3}, B: {3, 1, 2} -> " + areTheyEquals(A1, B1)); // true

        int[] A3 = {1, 1, 3};
        int[] B3 = {3, 1, 2};
        System.out.println("A: {1, 1, 3}, B: {3, 1, 1} -> " + areTheyEquals(A3, B3));
        System.out.println("A: {1, 1, 3}, B: {3, 1, 1} -> " + areTheyEqual(A3, B3));

        int[] A2 = {1, 2, 3};
        int[] B2 = {1, 1, 2};
        System.out.println("A: {1, 2, 3}, B: {1, 1, 2} -> " + areTheyEquals(A2, B2)); // false (missing a '3', extra '1')


        int[] s_array = sortArray(new int[]{5, 3, 8, 1, 2});
        System.out.println(Arrays.toString(s_array));

        int[] s_array2 = selectiveSort(new int[]{5, 3, 8, 1, 2});
        System.out.println(Arrays.toString(s_array2));

        int[] s_array3 = insertionSort(new int[]{5, 3, 8, 1, 2});
        System.out.println(Arrays.toString(s_array3));

        int[] s_array4 = mergeSort(new int[]{5, 3, 8, 1, 2});
        System.out.println(Arrays.toString(s_array4));

        int[] s_array5 = quickSort2(new int[]{5, 3, 8, 1, 2}, 0, 4);
        System.out.println(Arrays.toString(s_array5));

        // i have a string array and i want to sort it names based on the length of the string
        String[] names = {"Charlie", "Alice", "Bob", "David"};
        Arrays.sort(names, (a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println(Arrays.toString(names)); // Output: [Bob, Alice, David, Charlie]

        // sort based on the first character
        Arrays.sort(names);
        System.out.println(Arrays.toString(names)); // Output: [Alice, Bob, Charlie, David]
        // reverse the order
        Arrays.sort(names, Collections.reverseOrder());
        System.out.println(Arrays.toString(names)); // Output: [Alice, Bob, Charlie, David]


        // Example usage of countSubarrays
        int[] arr = {3, 4, 1, 6, 2};
        int[] subarrayCounts = countSubarrays(arr);
        System.out.println("Subarray counts: " + Arrays.toString(subarrayCounts)); // Output: [1, 3, 5, 7]
    }

    // Given two arrays A and B of length N, determine if there is a way to make A equal to B
    // by reversing any subarrays from array B any number of times.
    private static boolean areTheyEqual(int[] arr_a, int[] arr_b) {
        if (arr_a.length != arr_b.length) {
            return false;
        }
        Arrays.sort(arr_a);
        Arrays.sort(arr_b);
        return Arrays.equals(arr_a, arr_b);
    }

    private static boolean areTheyEquals(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }

        int[] b_copy = new int[b.length];
        System.arraycopy(b, 0, b_copy, 0, b.length);

        for (int i = 0; i < a.length; i++) {
            int currentElement = a[i];
            boolean found = false;
            for (int j = 0; j < b_copy.length; j++) {
                if (b_copy[j] == currentElement) {
                    b_copy[j] = Integer.MIN_VALUE;
                    found = true;
                    break;
                }
            }

            if (!found) {
                return false;
            }
        }

        return true;
    }

    // before doing anything i want to learn how to sort the array in java 8
    // bubble sort time and space complexity is O(n^2) and O(1) respectively
    private static int[] sortArray(int[] arr) {
        // do not use Arrays.sort() method normally how we sort the array in java
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return arr;
    }

    // selective sort time and space complexity is O(n^2) and O(1) respectively
    private static int[] selectiveSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // swap arr[i] and arr[minIndex]
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
        return arr;
    }

    // insertion sort time and space complexity is O(n^2) and O(1) respectively
    private static int[] insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            // Move elements of arr[0..i-1], that are greater than key,
            // to one position ahead of their current position
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        return arr;
    }

    // merge sort time and space complexity is O(n log n) and O(n) respectively
    private static int[] mergeSort(int[] arr) {
        if (arr.length <= 1) {
            return arr;
        }

        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        int[] sortedLeft = mergeSort(left);
        int[] sortedRight = mergeSort(right);

        return merge(sortedLeft, sortedRight);
    }

    private static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }


    // quick sort without using java inbuild time and space complexity is O(n log n) and O(log n) respectively
    private static int[] quickSort(int[] arr) {
        if (arr.length <= 1) {
            return arr;
        }

        int pivot = arr[arr.length / 2];
        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();
        ArrayList<Integer> middle = new ArrayList<>();

        for (int num : arr) {
            if (num < pivot) {
                left.add(num);
            } else if (num > pivot) {
                right.add(num);
            } else {
                middle.add(num);
            }
        }

        int[] sortedLeft = quickSort(left.stream().mapToInt(i -> i).toArray());
        int[] sortedRight = quickSort(right.stream().mapToInt(i -> i).toArray());

        return concat(sortedLeft, middle.stream().mapToInt(i -> i).toArray(), sortedRight);
    }


    private static int[] quickSort1(int[] arr) {
        if (arr.length <= 1) {
            return arr;
        }

        int pivot = arr[arr.length / 2];
        int[] left = Arrays.stream(arr).filter(x -> x < pivot).toArray();
        int[] right = Arrays.stream(arr).filter(x -> x > pivot).toArray();
        int[] middle = Arrays.stream(arr).filter(x -> x == pivot).toArray();

        return concat(quickSort1(left), middle, quickSort1(right));
    }

    private static int[] concat(int[] left, int[] middle, int[] right) {
        int[] result = new int[left.length + middle.length + right.length];
        System.arraycopy(left, 0, result, 0, left.length);
        System.arraycopy(middle, 0, result, left.length, middle.length);
        System.arraycopy(right, 0, result, left.length + middle.length, right.length);
        return result;
    }

    private static int[] quickSort2(int[] arr, int low, int high) {
        if (low < high) {
            // pi is partitioning index, arr[pi] is now at right place
            int pivotIndex = partition(arr, low, high);

            // Recursively sort elements before partition and after partition
            quickSort2(arr, low, pivotIndex - 1);
            quickSort2(arr, pivotIndex + 1, high);
        }
        return arr;
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        // swap arr[i + 1] and arr[high] (or pivot)
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static int[] countSubarrays(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];

        // Left: count elements to the left that are less than arr[i]
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i : i - stack.peek() - 1;
            stack.push(i);
        }

        // Right: count elements to the right that are less than arr[i]
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i - 1 : stack.peek() - i - 1;
            stack.push(i);
        }

        for (int i = 0; i < n; i++) {
            res[i] = 1 + left[i] + right[i];
        }
        return res;
    }


}
