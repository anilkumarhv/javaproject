
public class TrappingRainWater {

    public static void main(String[] args) {
        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("Trapped Rainwater: " + trap(height));
        // Example usage
        int[] height1 = {4, 2, 0, 3, 2, 5};
        System.out.println("Trapped Rainwater 2: " + trap(height1));

        // Brute force example
        int[] height2 = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        System.out.println("Trapped Rainwater (Brute Force): " + trapBruteForce(height2));
        // Brute force example 2
        int[] height3 = {4, 2, 0, 3, 2, 5};
        System.out.println("Trapped Rainwater 2 (Brute Force): " + trapBruteForce(height3));
    }

    /*
     *  Traps rainwater based on the heights of the bars.
     *  This algorithm uses a two-pointer approach to calculate the amount of water that can be trapped.
     * */
    private static int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int water = 0;
        int leftMax = height[left];
        int rightMax = height[right];

        while (left < right) {
            if (height[left] < height[right]) {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
            } else {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
            }
        }

        return water;
    }

    /*
     *  This method calculates the amount of water that can be trapped after raining.
     *  it uses a brute force approach to calculate the water trapped at each index.
     *  time complexity is O(n^2) and space complexity is O(1).
     *  This is not the most efficient solution, but it is straightforward and easy to understand.
     *  It iterates through each index and calculates the maximum height to the left and right,
     * */

    private static int trapBruteForce(int[] height) {
        int n = height.length;
        if (n == 0) return 0;

        int water = 0;

        for (int i = 0; i < n; i++) {
            int leftMax = 0, rightMax = 0;

            // Find the maximum height to the left of the current index
            for (int j = 0; j < i; j++) {
                leftMax = Math.max(leftMax, height[j]);
            }

            // Find the maximum height to the right of the current index
            for (int j = i + 1; j < n; j++) {
                rightMax = Math.max(rightMax, height[j]);
            }

            // Water trapped at current index is the minimum of left and right max minus the height at that index
            water += Math.max(0, Math.min(leftMax, rightMax) - height[i]);
        }

        return water;
    }
}
