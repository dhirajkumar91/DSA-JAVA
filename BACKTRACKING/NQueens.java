package BACKTRACKING;

public class NQueens {
    public static boolean isSafe(char board[][], int row, int col) {
        //vertical up
        for(int i=row-1; i>=0; i--) {
            if(board[i][col] == 'Q') {
                return false;
            }
        }
        //diagonal left up
        for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }
        //diagonal right up
        for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++) {
            if(board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }

    public static void nQueens(char board[][], int row) {
        //base case
        if(row == board.length) {
            printBoard(board);
            count++;
            return;
        }
        //column loop
        for(int j=0; j<board.length; j++) {
            if(isSafe(board, row, j)) {
                board[row][j] = 'Q';
                nQueens(board, row+1); //function call
                board[row][j] = 'x'; //backtracking step
            }
        }
    }

    public static void printBoard(char board[][]) {
        System.out.println("------chess board------");
        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board.length; j++) {
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    static int count = 0;
    public static void main(String[] args) {
        int n = 5;
        char board[][] = new char[n][n];
        //initialize
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                board[i][j] = 'x';
            }
        }
        nQueens(board, 0);
        System.out.println("total ways to solve n queens = "+count);
    }
}


//using list

// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.List;

// public class NQueens {
//     public static List<List<String>> nQueens(int n) {
//         List<List<String>> result = new ArrayList<>();
//         char board[][] = new char[n][n];
//         //initializing
//         for(char row[] : board) {
//             Arrays.fill(row, 'x');  
//         }

//         backtrack(result, board, 0, n);
//         return result;
//     }

//     public static void backtrack(List<List<String>> result, char board[][], int row, int n) {
//         //base case
//         if(row == n) {
//             result.add(construct(board));
//             return;
//         }

//         for(int col = 0; col < n; col++) {
//             if(isSafe(board, row, col, n)) {
//                 board[row][col] = 'Q';
//                 backtrack(result, board, row+1, n); //function calling
//                 board[row][col] = 'x'; //backtrack step
//             }
//         }
//     }

//     public static boolean isSafe(char board[][], int row, int col, int n) {
//         //vertical up
//         for(int i=0; i<row; i++) {
//             if(board[i][col] == 'Q') {
//                 return false;
//             }
//         }

//         //upper left diagonal
//         for(int i=row-1, j=col-1; i>=0 && j>=0; i--, j--) {
//             if(board[i][j] == 'Q') {
//                 return false;
//             }
//         }

//         //upper right diagonal
//         for(int i=row-1, j=col+1; i>=0 && j<n; i--, j--) {
//             if(board[i][j] == 'Q') {
//                 return false;
//             }
//         }

//         return true;
//     }

//     public static List<String> construct(char board[][]) {
//         List<String> solution = new ArrayList<>();
//         for(char[] row : board) {
//             solution.add(new String(row));
//         }
//         return solution;
//     }
//     public static void main(String[] args) {
//         NQueens solver = new NQueens();
//         int n = 4;
//         List<List<String>> solutions = solver.nQueens(n);
//         for(List<String> solution : solutions) {
//             for(String row : solution) {
//                 System.out.println(row);
//             }
//             System.out.println();
//         }
//     }
// }