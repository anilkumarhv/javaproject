import java.util.*;
import java.util.stream.Stream;

public class MatrixTraversal {
    public static void main(String[] args) {
//        String[][] matrix = {
//                {"1", "2", "3"},
//                {"4", "5", "6"},
//                {"7", "8", "9"}
//        };
        String[][] matrix = {
                {"1", "A", "5", "7", "B", "N"},
                {"2", "B", "6", "8", "K", "R"},
                {"5", "Q", "N", "3", "B", "1"},
        };
        matrixTraversal(matrix);
    }

    private static void matrixTraversal(String[][] matrix) {
        int rowLength = matrix.length;
        int colLength = matrix[0].length;

        String[] diagonals = new String[rowLength + colLength - 1];

        String[][] rerr = new String[rowLength + colLength - 1][colLength];
        for (int i = 0; i < rowLength; i++) {
            for (int j = 0; j < colLength; j++) {
                diagonals[i + j] += matrix[i][j];
                rerr[i + j][j] = matrix[i][j];
            }
        }

        List<String> finalres = new ArrayList<>(Arrays.asList(rerr[0]));
        for (int x = 1; x < rerr.length; x++) {
            if (x % 2 == 1) {
                finalres.addAll(Arrays.asList(rerr[x]));
            } else {
                finalres.addAll(Arrays.asList(rerr[x]));
            }
        }
        finalres.stream().filter(Objects::nonNull).forEach(System.out::print);
        System.out.println("\n");
        System.out.println(finalres);
        List<String> res = new ArrayList<>();
        res.addAll(Arrays.asList(diagonals[0]));
        for (int x = 1; x < diagonals.length; x++) {
            if (x % 2 == 1) {
                res.add(diagonals[x]);
            } else {
                res.add(diagonals[x]);
            }
        }

        System.out.println(res);

    }
}
