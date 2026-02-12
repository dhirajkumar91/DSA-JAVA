public class transposeMatrix {
    public static void transpose(int matrix[][]) {
        int row = matrix.length, col = matrix[0].length;
        int transpose[][] = new int[col][row];
        for(int i=0; i<row; i++) {
            for(int j=0; j<col; j++) {
                transpose[j][i] = matrix[i][j];
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int matrix[][] = {{10, 20, 30},
                          {15, 25, 35},
                           {18, 19, 17}};
        transpose(matrix);
    }
}
