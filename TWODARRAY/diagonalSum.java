public class diagonalSum {

    public static int diagonal_Sum(int matrix[][]) {
        int sum = 0;

        // Brute Force approach, T.C.=O(n^2)
        // for(int i=0; i<matrix.length; i++) {
        //     for(int j=0; j<matrix[0].length; j++) {
        //         if(i == j) {
        //             sum += matrix[i][j];
        //         }
        //         else if(i+j == matrix.length-1) {
        //             sum += matrix[i][j];
        //         }
        //     }
        // }
        // return sum;

        // Code with linear t.c. which is O(n)
        for(int i=0; i<matrix.length; i++) {
            //primary diagonal
            //for the addition of pd elements: i=j means i=i
            sum += matrix[i][i];
            //secondary diagonal
            //for the addition of sd elements: i+j=matrix.length-1 => j=matrix.length-i-1
            if(i != matrix.length-1-i) {
                sum += matrix[i][matrix.length-i-1];
            }          
        }
        return sum;
    }
    public static void main(String[] args) {
        int matrix[][] = {{1, 2, 3, 4},
                          {5, 6, 7, 8},
                          {9, 10, 11, 12},
                          {13, 14, 15, 16}};

        System.out.println("sum = " + diagonal_Sum(matrix));
    }
}
