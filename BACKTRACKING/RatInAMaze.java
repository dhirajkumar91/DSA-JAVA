package BACKTRACKING;

public class RatInAMaze {
    // public static boolean isSafe(int maze[][], int x, int y) {
    //     // if (x, y outside maze) return false
    //     return (x >= 0 && x < maze.length && y>=0 && y < maze.length && maze[x][y] == 1);
    // }


    public static void print(int sr, int sc, int er, int ec, String s, int [][] maze) {
        if(sr<0 || sc<0) return;
        if(sr>er || sc>ec) return;
        if(sr==er && sc==ec) {
            System.out.println(s);
            return;
        }
        if(maze[sr][sc] == 0) return; //pahle se 0 hai means blocked hai
        if(maze[sr][sc] == -1) { //pahle se hi visited hai
            return;
        }
        //check laga dena hai ki visit ho chuka
        maze[sr][sc] = -1;
        // go right
        print(sr, sc+1, er, ec, s+"R", maze);
        // go down
        print(sr+1, sc, er, ec, s+"D", maze);
        // go left
        print(sr, sc-1, er, ec, s+"L", maze);
        // go up
        print(sr-1, sc, er, ec, s+"U", maze);

        //backtracking
        maze[sr][sc] = 1;

    }

    public static void printMaze(int maze[][]) {
        for(int i=0; i<maze.length; i++) {
            for(int j=0; j<maze[0].length; j++) {
                System.out.print(maze[i][j]+" ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        int maze[][] = {{1, 0, 0, 0},
                        {1, 1, 0, 1},
                        {0, 1, 0, 0},
                        {1, 1, 1, 1}};
        // int rows = 4;
        // int cols = 4;

        print(0, 0, maze.length-1, maze[0].length-1, "", maze);
        printMaze(maze);
    }
}
