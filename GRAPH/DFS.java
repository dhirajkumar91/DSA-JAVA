package GRAPH;

import java.util.ArrayList;
import java.util.Stack;

public class DFS {
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    static void createGraph(ArrayList<Edge> graph[]) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));
        graph[5].add(new Edge(5, 5, 1));
    }

    // T.C = O(V+E) recursive method
    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean vis[]) {
        // visit
        System.out.print(curr + " ");
        vis[curr] = true;

        // for neighbours of current
        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!vis[e.dest]) { // checking that neighbour is visited or not
                dfs(graph, e.dest, vis);
            }
        }
    }

    // Iterative DFS using stack
    public static void dfs2(ArrayList<Edge>[] graph, int start) {
        boolean[] visited = new boolean[graph.length];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int curr = stack.pop();

            if (!visited[curr]) {
                System.out.print(curr + " ");
                visited[curr] = true;

                // Push all unvisited neighbors
                // for (Edge e : graph[curr]) {
                //     if (!visited[e.dest]) {
                //         stack.push(e.dest);
                //     }
                // }
                //or
                for(int i=0; i<graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    if(!visited[e.dest]) {
                        stack.push(e.dest);
                    }
                }
            }
        }
    }
    public static void main(String[] args) {
        /* 
                  1 --- 3
                 /      | \
                0       |   5 -- 6
                \       |  /
                 2 ---- 4

         */

         int V = 7;
         @SuppressWarnings("unchecked")
         ArrayList<Edge> graph[] = new ArrayList[V];
         createGraph(graph);
         dfs(graph, 0, new boolean[V]);

        System.out.println("DFS traversal (using stack):");
        dfs2(graph, 0);
    }
}
