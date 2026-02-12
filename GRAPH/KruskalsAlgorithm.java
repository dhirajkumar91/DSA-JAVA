package GRAPH;

import java.util.ArrayList;
import java.util.Collections;

public class KruskalsAlgorithm {
    static class Edge implements Comparable<Edge> {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }

        @Override
        public int compareTo(Edge e2) {
            return this.wt - e2.wt;
        }
    }

    static void createGraph(ArrayList<Edge> edges) {
        //edges
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 15));
        edges.add(new Edge(0, 3, 30));
        edges.add(new Edge(0, 3, 40));
        edges.add(new Edge(0, 3, 50));
    }

    static int n = 4;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    static void init() {
        for(int i=0; i<n; i++) {
            par[i] = i;
        }
    }

    public static int find(int x) {
        if(par[x] == x) {
            return x;
        }

        return par[x] = find(par[x]);
    }

    public static void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if(rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        } else if(rank[parA] < rank[parB]) {
            par[parA] = parB;
        } else {
            par[parB] = parA;
        }
    }

    public static void kruskalsMST(ArrayList<Edge> edges, int V) {
        init();
        Collections.sort(edges); // O(ElogE)
        int mstCost = 0;
        int count = 0; // tracking that how many edges have been included in the MST, We need only V-1 edges to connect all vertices

        for(int i=0; count<V-1; i++) { // O(V)
            Edge e = edges.get(i); // each edge has (src, dest, wt)

            int parA = find(e.src); //src = a
            int parB = find(e.dest); //dest = b
            if(parA != parB) { // if parA = parB then we have to do nothing because it is the condition of cycle formation
                union(e.src, e.dest);
                mstCost += e.wt;
                count++;
            }
        } // Total T.C = O(V+ElogE)

        System.out.println(mstCost);
    }
    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> edges = new ArrayList<>();
        createGraph(edges);
        kruskalsMST(edges, V);
    }
}
