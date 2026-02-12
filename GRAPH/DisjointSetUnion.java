package GRAPH;

public class DisjointSetUnion {
    static int n = 7;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    public static void init() { // initialization function
        for(int i=0; i<n; i++) {
            par[i] = i; // initially har element khud ka parent hai
        }
    }

    public static int find(int x) { // T.C = O(4k) i.e constant
        if(x == par[x]) {
            return x;
        }

        // return find(par[x]); // or for more optimized time complexity we can do as below
        return par[x] = find(par[x]); // path compression
    }

    public static void union(int a, int b) { // T.C = O(4k) i.e constant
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
    public static void main(String[] args) {
        init();
        System.out.println(find(3));
        union(1, 3);
        System.out.println(find(3));
        union(2, 4);
        union(3, 6);
        union(1, 4);
        System.out.println(find(3));
        System.out.println(find(4));
        union(1, 5);
    }
}
