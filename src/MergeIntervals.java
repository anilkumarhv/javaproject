import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
//        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        ArrayList<int[]> merged = new ArrayList<>();

        int[] prev = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= prev[1]) {
                // Overlapping intervals, merge them
                prev[1] = Math.max(prev[1], intervals[i][1]);
            } else {
                // Non-overlapping interval, add the previous one to the result
                merged.add(prev);
                prev = intervals[i];
            }
        }
        // Add the last interval
        merged.add(prev);
        // Convert ArrayList to int[][]
        return merged.toArray(new int[merged.size()][]);
    }


    // variant question: merge two sorted intervals
    public int[][] mergeTwoSortedIntervals(int[][] intervals1, int[][] intervals2) {
        int n1 = intervals1.length, n2 = intervals2.length;
        int[][] merged = new int[n1 + n2][2];
        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {
            if (intervals1[i][0] < intervals2[j][0]) {
                merged[k++] = intervals1[i++];
            } else {
                merged[k++] = intervals2[j++];
            }
        }

        while (i < n1) {
            merged[k++] = intervals1[i++];
        }

        while (j < n2) {
            merged[k++] = intervals2[j++];
        }

        return merge(merged);
    }

    public static void main(String[] args) {
        MergeIntervals mi = new MergeIntervals();
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] mergedIntervals = mi.merge(intervals);
        for (int[] interval : mergedIntervals) {
            System.out.println(Arrays.toString(interval));
        }

        int[][] intervals1 = {{3, 11}, {14, 15}, {18, 22}, {23, 24}, {25, 26}};
        int[][] intervals2 = {{2, 8}, {13, 20}};

        int[][] mergedTwoSorted = mi.mergeTwoSortedIntervals(intervals1, intervals2);
        System.out.println("Merged Two Sorted Intervals:");
        for (int[] interval : mergedTwoSorted) {
            System.out.println(Arrays.toString(interval));
        }

    }
}
