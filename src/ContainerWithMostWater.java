public class ContainerWithMostWater {

    /**
     * Given n non-negative integers a1, a2, ..., an, where each represents a point at coordinate (i, ai).
     * n vertical lines are drawn such that the two endpoints of line i is at (i, ai) and (i, 0).
     * Find two lines that together with x-axis forms a container, such that the container contains the most water.
     * Note: You may not slant the container.
     *
     * @param height array of heights
     * @return maximum area of water that can be contained
     */
    public static int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int currentArea = (right - left) * Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, currentArea);

            // Move the pointer pointing to the shorter line
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxArea;
    }

    /*
     *  Use a two-pointer approach to find the maximum area.
     *  The idea is to start with the widest container and then move the pointers inward,
     *  always keeping the taller line to maximize the area.
     *  *  Time Complexity: O(n), where n is the number of elements in the height array.
     * */

    private static int maxAreaTwoPointer(int[] height) {
        if (height.length < 2) return 0;

        int maxArea = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int currentArea = (j - i) * Math.min(height[i], height[j]);
                maxArea = Math.max(maxArea, currentArea);
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Maximum area: " + maxArea(height)); // Output: 49

        // Example with two-pointer approach
        int[] height2 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Maximum area (Two Pointer): " + maxAreaTwoPointer(height2)); // Output: 49
        // Example with empty array
        int[] height3 = {};
        System.out.println("Maximum area (Empty Array): " + maxArea(height3)); // Output: 0
        // Example with single element
        int[] height4 = {5};
        System.out.println("Maximum area (Single Element): " + maxArea(height4)); // Output: 0
        // Example with two elements
        int[] height5 = {1, 1};
        System.out.println("Maximum area (Two Elements): " + maxArea(height5)); // Output: 1
        // Example with all elements the same
        int[] height6 = {3, 3, 3, 3};
        System.out.println("Maximum area (All Same): " + maxArea(height6)); // Output: 9
    }
}
