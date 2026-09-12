import java.util.ArrayList;
import java.util.PriorityQueue;

public class Graph_2 {
    static class Edge {
        int src;
        int dest;
        int wt;

        Edge(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1, 2));
        graph[0].add(new Edge(0,2, 4));

        graph[1].add(new Edge(1,3, 7));
        graph[1].add(new Edge(1,2, 1));

        graph[2].add(new Edge(2,4, 3));

        graph[3].add(new Edge(3,5, 1));

        graph[4].add(new Edge(4,3, 2));
        graph[4].add(new Edge(4,5, 5));
    }

    public static class Pair implements Comparable<Pair> {
        int node;
        int dist;

        Pair(int node, int dist) {
            this.node = node;
            this.dist = dist;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.dist - p2.dist;
        }
    }

    // O(E + E log(V))
    public static void Dijkstra(ArrayList<Edge> graph[], int src, int V) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        boolean[] visit = new boolean[V];
        int[] dist = new int[V];
        for (int i=0; i < V; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

//        for (int i=1; i < dist.length; i++) {
//            dist[i] = Integer.MAX_VALUE;
//        }

        pq.add(new Pair(src, 0));
        while (!pq.isEmpty()) {
            Pair curr = pq.remove();
            if (!visit[curr.node]) {
                visit[curr.node] = true;
                for (int i=0; i < graph[curr.node].size(); i++) {
                    Edge e = graph[curr.node].get(i);
                    int u = e.src;
                    int v = e.dest;
                    if (dist[u] + e.wt < dist[v]) {
                        dist[v] = dist[u] + e.wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }

        for (int i=0; i < dist.length; i++) {
            System.out.print(dist[i]+" ");
        }
    }


    public static void createGraph2(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1, 2));
        graph[0].add(new Edge(0,2, 4));

        graph[1].add(new Edge(1,2, -4));

        graph[2].add(new Edge(2,3, 2));

        graph[3].add(new Edge(3,4, 4));

        graph[4].add(new Edge(4,1, -1));
    }

    // O(V * E)
    public static void bellmanFord(ArrayList<Edge> graph[], int src, int V) {
        int[] dist = new int[V];
        for (int i=0; i < V; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        for (int k=0; k < V-1; k++) {  // O(V)
            //  O(E)
            for (int i=0; i < V; i++) {
                for (int j=0; j < graph[i].size(); j++) {
                    Edge e = graph[i].get(j);
                    int u = e.src;
                    int v = e.dest;
                    if (dist[u] != Integer.MAX_VALUE && (dist[u] + e.wt < dist[v])) {
                        dist[v] = dist[u] + e.wt;
                    }
                }
            }
        }

        for (int i=0; i < dist.length; i++) {
            System.out.print(dist[i]+" ");
        }

        // to detect -ve weight cycle
        for (int i=0; i < V; i++) {
            for (int j=0; j < graph[i].size(); j++) {
                Edge e = graph[i].get(j);
                int u = e.src;
                int v = e.dest;
                if (dist[u] != Integer.MAX_VALUE && (dist[u] + e.wt < dist[v])) {
                    System.out.println("negative weight cycle");
                }
            }
        }
    }


    public static void createGraph3(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1, 10));
        graph[0].add(new Edge(0,2, 15));
        graph[0].add(new Edge(0,3, 30));

        graph[1].add(new Edge(1,0, 10));
        graph[1].add(new Edge(1,3, 40));

        graph[2].add(new Edge(2,0, 15));
        graph[2].add(new Edge(2,3, 50));

        graph[3].add(new Edge(3,1, 40));
        graph[3].add(new Edge(3,2, 50));

    }

    public static class Pair2 implements Comparable<Pair2> {
        int node;
        int cost;

        Pair2(int node, int cost) {
            this.node = node;
            this.cost = cost;
        }

        @Override
        public int compareTo(Pair2 p2) {
            return this.cost - p2.cost;
        }
    }

    // O(E * log(E))
    public static int prim_mst(ArrayList<Edge> graph[], int src, int V) {
        int mstCost = 0;
        PriorityQueue<Pair2> pq = new PriorityQueue<>();  // non-mst set
        boolean[] visited = new boolean[V];  // mst set

        pq.add(new Pair2(src, 0));
        while (!pq.isEmpty()) {
            Pair2 curr = pq.remove();
            if (!visited[curr.node]) {
                visited[curr.node] = true;
                mstCost += curr.cost;
                for (int i=0; i < graph[curr.node].size(); i++) {
                    Edge e = graph[curr.node].get(i);
                    if (!visited[e.dest]) {
                        pq.add(new Pair2(e.dest, e.wt));
                    }
                }
            }
        }
        return mstCost;
    }

    public static void main(String[] args) {
        int V1 = 6;
        ArrayList<Edge> graph[] = new ArrayList[V1];
        createGraph(graph);
        Dijkstra(graph, 0, V1);
        System.out.println();

        int V2 = 5;
        ArrayList<Edge> graph2[] = new ArrayList[V2];
        createGraph2(graph2);
        bellmanFord(graph2, 0, V2);
        System.out.println();

        int V3 = 4;
        ArrayList<Edge> graph3[] = new ArrayList[V3];
        createGraph3(graph3);
        System.out.println(prim_mst(graph3, 0, V3));
    }
}
