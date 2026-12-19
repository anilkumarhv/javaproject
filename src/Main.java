import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        String[][] matrix = {
                {"1", "A", "5", "7", "B", "N"},
                {"2", "B", "6", "8", "K", "R"},
                {"5", "Q", "N", "3", "B", "1"},
        };
//        String[][] matrix = {
//                {"1", "A"},
//                {"2", "B"}
//        };

//        printDiagonals(matrix);
        printDiagonalsTopToBottom(matrix);
    }

    static void printDiagonals(String[][] matrix) {
        int rowLength = matrix.length;
        int colLength = matrix[0].length;

        for (int i = 0; i < rowLength; i++) {
            StringBuffer stringBuffer = new StringBuffer();
            int fw = i;
            int bw = 0;
            while (fw >= 0) {
                stringBuffer.append(matrix[fw][bw]);
                fw = fw - 1;
                bw = bw + 1;
            }
            System.out.print(stringBuffer.append(","));
        }
        for (int i = 1; i <= colLength - 1; i++) {
            StringBuffer stringBuffer = new StringBuffer();
            int fw = colLength - 1;
            int bw = i;
            while (bw <= rowLength - 1 && fw >= 0) {
                stringBuffer.append(matrix[fw][bw]);
                fw = fw - 1;
                bw = bw + 1;
            }
            System.out.print(stringBuffer.append(","));
        }
    }

    static void printDiagonalsTopToBottom(String[][] matrix) {
        int rowLength = matrix.length;
        int colLength = matrix[0].length;

        for (int i = 0; i < colLength; i++) {
            StringBuffer stringBuffer = new StringBuffer();
            int fw = i;
            int bw = 0;
            while (fw >=0 && bw <= rowLength-1) {
                stringBuffer.append(matrix[bw][fw]);
                fw = fw - 1;
                bw = bw + 1;
            }
            System.out.print(stringBuffer.append(","));
        }

        for (int i = 1; i <= rowLength - 1; i++) {
            StringBuffer stringBuffer = new StringBuffer();
            int fw = colLength - 1;
            int bw = i;
            while (bw <= rowLength - 1 && fw >= 0) {
                stringBuffer.append(matrix[bw][fw]);
                fw = fw - 1;
                bw = bw + 1;
            }
            System.out.print(stringBuffer.append(","));
        }
    }
}


