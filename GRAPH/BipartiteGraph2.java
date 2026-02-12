package GRAPH;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

// We're using the principle:

// Acyclic graph (i.e., a forest or tree) ⇒ always bipartite

// Even-length cycles only ⇒ still bipartite

// Presence of any odd-length cycle ⇒ not bipartite

public class BipartiteGraph2 {
    static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    static void createGraph(ArrayList<Edge>[] graph) {
        for(int i=0; i<graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
    }

    // using BFS
    // public static boolean isBipartite(ArrayList<Edge>[] graph) {
    //     boolean vis[] = new boolean[graph.length];
    //     int level[] = new int[graph.length];

    //     for(int i=0; i<graph.length; i++) {
    //         if(!vis[i]) {
    //             if(!bfsCheck(graph, i, vis, level)) {
    //                 return false; // odd-length cycle detected
    //             }
    //         }
    //     }

    //     return true;
    // }

    // public static boolean bfsCheck(ArrayList<Edge>[] graph, int start, boolean vis[], int level[]) {
    //     Queue<Integer> q = new LinkedList<>();

    //     q.add(start);
    //     vis[start] = true;
    //     level[start] = 0;

    //     while(!q.isEmpty()) {
    //         int curr = q.remove();
    //         for(int i=0; i<graph[curr].size(); i++) {
    //             Edge e = graph[curr].get(i);

    //             if(!vis[e.dest]) {
    //                 vis[e.dest] = true;
    //                 level[e.dest] = level[curr] + 1;
    //                 q.add(e.dest);
    //             } else {
    //                 // if already visited -> check for odd-cycle
    //                 if((level[e.dest]%2) == (level[curr]%2)) {
    //                     // same level parity -> odd-length cycle
    //                     return false;
    //                 }
    //             }
    //         }
    //     }

    //     return true;
    // }


    // Using DFS 
    public static boolean isBipartite(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        int level[] = new int[graph.length];

        for(int i=0; i<graph.length; i++) {
            if(!vis[i]) {
                if(!dfs(graph, i, -1, 0, vis, level)) {
                    return false; // Odd-length cycle detected
                }
            }
        }

        return true;
    }

    public static boolean dfs(ArrayList<Edge>[] graph, int curr, int parent, int currLevel, boolean vis[], int level[]) {
        vis[curr] = true;
        level[curr] = currLevel;

        for(int i=0; i<graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if(!vis[e.dest]) {
                if(!dfs(graph, e.dest, curr, currLevel+1, vis, level)) {
                    return false;
                }
            } else if(e.dest != parent) {
                // found a back edge
                if((level[curr] - level[e.dest])%2 == 0) {
                    return false; // Odd-length cycle detected
                }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);

        System.out.println(isBipartite(graph));
    }
}
