package DAA;

public class FloydWarshallAlgo {
    final static int inf = 99999;

    public static void floydWarshall(int graph[][]) {
        int n = graph.length;
        int dist[][] = new int[n][n];

        //step 1: Initialize distance matrix same as input graph
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        //step 2: Apply Floyd-Warshall
        for(int k=0; k<n; k++) {
            for(int i=0; i<n; i++) {
                for(int j=0; j<n; j++) {
                    if(dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        printSolution(dist);
    }

    public static void printSolution(int dist[][]) {
        int n = dist.length;
        System.out.println("Shortest distances between every pair of vertices:");
        for(int i=0; i<n; i++) {
            for(int j=0; j<n; j++) {
                if(dist[i][j] == inf) {
                    System.out.print("inf ");
                } else {
                    System.out.print(dist[i][j] + "  ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int graph[][] = {
                        {0, 3, 8, inf, -4},
                        {inf, 0, inf, 1, 7},
                        {inf, 4, 0, inf, inf},
                        {2, inf, -5, 0, inf},
                        {inf, inf, inf, 6, 0}
        };

        floydWarshall(graph);
    }
}
