public class Solutions {

    // i want to learn data structures and algorithms in java 8
    // i want to learn how to implement data structures like linked list, stack, queue, etc. in java 8
    // i want to learn how to implement algorithms like sorting, searching, etc. in java 8
    public static void main(String[] args) {
        // This is the main method where you can test your data structures and algorithms
        System.out.println("Welcome to Data Structures and Algorithms in Java 8!");

        // You can create instances of your data structures here and test them
        // For example, you can create a ResizableArrayList, LinkedList, Stack, Queue, etc.
    }
    // You can also implement algorithms like sorting, searching, etc. here
    // For example, you can implement bubble sort, quick sort, binary search, etc.
    // You can also implement data structures like linked list, stack, queue, etc. here

    // first strat with sorting algorithms like bubble sort, selection sort, insertion sort, quick sort, merge sort, etc.

    // implement bubble sort and explain how it works
    // Bubble Sort is a simple sorting algorithm that repeatedly steps through the list,
    // compares adjacent elements and swaps them if they are in the wrong order. The pass through the
    private static int[] bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // If no two elements were swapped by inner loop, then break
            if (!swapped) {
                break;
            }
        }
        return arr;
    }


}
