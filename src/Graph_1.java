import java.util.ArrayList;
import java.util.Stack;

public class Graph_1 {
    class Edge {
        int src;
        int dest;

        Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    public void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,2));

        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,3));

        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,4));

        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,4));
        graph[3].add(new Edge(3,5));

        graph[4].add(new Edge(4,2));
        graph[4].add(new Edge(4,3));
        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,3));
        graph[5].add(new Edge(5,4));
        graph[5].add(new Edge(5,6));

        graph[6].add(new Edge(6,5));
    }

    // O( V^V )
    public void allPath(ArrayList<Edge> graph[], boolean[] visit, int curr, int target, String path) {
        if (curr == target) {
            System.out.println(path);
            return;
        }
        for (int i=0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!visit[e.dest]) {
                visit[curr] = true;
                allPath(graph, visit, e.dest, target, path+e.dest);
                visit[curr] = false;
            }
        }
    }

    // O(V + E)
    public boolean hasCycleUndirected(ArrayList<Edge> graph[], boolean[] visit, int curr, int parent) {
        visit[curr] = true;
        for (int i=0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (visit[e.dest] && parent != e.dest) {
                return true;
            }
            if (!visit[e.dest]) {
                if (hasCycleUndirected(graph, visit, e.dest, curr)) {
                    return true;
                }
            }
        }
        return false;
    }


    public void createGraph2(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }
        graph[0].add(new Edge(0,2));
        graph[1].add(new Edge(1,0));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,0));
    }

    // O(V + E)
    public boolean hasCycleDirected(ArrayList<Edge> graph[], boolean[] visit, int curr, boolean[] rec) {
        visit[curr] = true;
        rec[curr] = true;

        for (int i=0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (rec[e.dest]) {
                return true;
            }
            if (!visit[e.dest]) {
                if (hasCycleDirected(graph, visit, e.dest, rec)) {
                    return true;
                }
            }
        }
        rec[curr] = false;
        return false;
    }


    public void createGraph3(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }
        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,1));

        graph[4].add(new Edge(4,0));
        graph[4].add(new Edge(4,1));

        graph[5].add(new Edge(5,0));
        graph[5].add(new Edge(5,2));
    }

    // O(V + E)
    public void topologicalSort(ArrayList<Edge> graph[], boolean[] visit, int curr, Stack<Integer> st) {
        visit[curr] = true;
        for (int i=0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!visit[e.dest]) {
                topologicalSort(graph, visit, e.dest, st);
            }
        }
        st.push(curr);
    }

    public void main(String[] args) {
        int V1 = 7;
        ArrayList<Edge> graph[] = new ArrayList[V1];
        createGraph(graph);

        boolean[] visit1 = new boolean[V1];
        String path = "0";
        allPath(graph, visit1, 0, 5, path);

        System.out.println(hasCycleUndirected(graph, visit1, 0, -1));


        int V2 = 4;
        ArrayList<Edge> graph2[] = new ArrayList[V2];
        createGraph2(graph2);

        boolean[] visit2 = new boolean[V2];
        boolean[] rec = new boolean[V2];
        for (int i=0; i < V2; i++) {
            if (!visit2[i]) {
                boolean isCycle = hasCycleDirected(graph2, visit2, 0, rec);
                if (isCycle) {
                    System.out.println(isCycle);
                    break;
                }
            }
        }


        int V3 = 6;
        ArrayList<Edge> graph3[] = new ArrayList[V3];
        createGraph3(graph3);

        boolean[] visit3 = new boolean[V3];
        Stack<Integer> st = new Stack<>();
        for (int i=0; i < V2; i++) {
            if (!visit3[i]) {
                topologicalSort(graph3, visit3, i, st);
            }
        }
        while (!st.isEmpty()) {
            System.out.println(st.peek());
            st.pop();
        }
    }
}
