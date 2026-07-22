package day4;

public class rotatematrix {
     public static void main(String[] args) {
        int[][] martix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int b[][] = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                b[j][2-i] = martix[i][j];
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }
}


