import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MakingLargeIsland {

    /*
     *  You are given an n x n binary matrix grid. You are allowed to change at most one 0 to be 1.
     *  Return the size of the largest island in grid after applying this operation.
     *  An island is a 4-directionally connected group of 1s.
     *
     * */

    /*
     *  directions for traversing the grid
     *  right, down, left, up
     * */
    private static final int[][] DIRECTIONS = {
            {0, 1},     // right
            {1, 0},     // down
            {0, -1},    // left
            {-1, 0}     // up

    };


    // Flood fill to label connected 1s as a region and return its area
    private static int labelIsland(int[][] grid, int row, int col, int region) {
        int n = grid.length;
        int area = 1;
        grid[row][col] = region; // Mark the cell with the region id

        for (int[] dir : DIRECTIONS) {
            int newRow = row + dir[0], newCol = col + dir[1];
            if (newRow < 0 || newRow >= n)
                continue;
            if (newCol < 0 || newCol >= n)
                continue;
            if (grid[newRow][newCol] != 1)
                continue;

            area += labelIsland(grid, newRow, newCol, region);
        }

        return area;
    }

    /*
     * * This method creates an island starting from the given row and column.
     * * It marks the cells of the island with a unique id and calculates its size.
     * */
    private static int createIsland(int[][] grid, int row, int col, Map<Integer, Integer> islandSizes) {
        int area = 1;
        Set<Integer> neighborRegions = new HashSet<>();
        int n = grid.length;

        for (int[] dirs : DIRECTIONS) {
            int newRow = row + dirs[0];
            int newCol = col + dirs[1];
            if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < n) {
                neighborRegions.add(grid[newRow][newCol]);
            }
        }

        for (int region : neighborRegions) {
            area += islandSizes.getOrDefault(region, 0);
        }

        return area;
    }

    private static int largestIsland(int[][] grid) {
        int n = grid.length;
        Map<Integer, Integer> regionsArea = new HashMap<>();
        regionsArea.put(0, 0); // Water has 0 area

        int largest = 0;

        // Start labeling islands from 2 to avoid confusion with 0/1
        int region = 2;

        // Step 1: Label all islands and store their areas
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int area = labelIsland(grid, i, j, region);
                    largest = Math.max(largest, area);
                    regionsArea.put(region, area);
                    region++;
                }
            }
        }

        // Step 2: Check each 0 and calculate potential max area
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    int area = createIsland(grid, r, c, regionsArea);
                    largest = Math.max(largest, area);
                }
            }
        }

        return largest;
    }

    public static void main(String[] args) {
        int[][] grid = {
                {1, 0},
                {0, 1}
        };

        System.out.println("Largest Island Size: " + largestIsland(grid)); // Output: 3

        int[][] grid1 = {
                {1, 1},
                {0, 1}
        };

        System.out.println("Largest Island Size: " + largestIsland(grid1)); // Output: 4

        int[][] grid2 = {
                {1, 1},
                {1, 1}
        };
        System.out.println("Largest Island Size: " + largestIsland(grid2)); // Output: 4

        int[][] grid3 = {
                {1, 0, 1, 0},
                {0, 0, 1, 1},
                {1, 0, 0, 0},
                {0, 1, 1, 1}
        };
        System.out.println("Largest Island Size: " + largestIsland(grid3)); // Output: 7

        int[][] grid4 = {
                {1, 1, 0, 1, 0},
                {1, 0, 0, 1, 0},
                {0, 0, 0, 1, 1},
                {0, 1, 0, 1, 0},
                {1, 1, 1, 0, 1}
        };
        System.out.println("Largest Island Size: " + largestIsland(grid4)); // Output: 11
    }
}

