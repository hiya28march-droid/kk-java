
import java.util.*;

class Edge {
    int v;
    int wt;

    Edge(int v, int wt) {
        this.v = v;
        this.wt = wt;
    }
}

public class dijkstra{

    static void dij(int src, ArrayList<ArrayList<Edge>> g, int V) {

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.add(new int[]{0, src});

        while (!pq.isEmpty()) {

            int u = pq.peek()[1];
            int d = pq.peek()[0];
            pq.poll();

            // Skip outdated entries
            if (d != dist[u]) {
                continue;
            }

            for (Edge edge : g.get(u)) {

                int v = edge.v;
                int wt = edge.wt;

                if (dist[u] + wt < dist[v]) {

                    dist[v] = dist[u] + wt;

                    pq.add(new int[]{dist[v], v});
                }
            }
        }

        for (int i = 0; i < V; i++) {
            System.out.println(
                "Distance from source " + src +
                " to " + i + " is " + dist[i]
            );
        }
    }

    public static void main(String[] args) {

        int V = 6;

        ArrayList<ArrayList<Edge>> g = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            g.add(new ArrayList<>());
        }

        g.get(0).add(new Edge(1, 2));
        g.get(0).add(new Edge(2, 4));

        g.get(1).add(new Edge(2, 1));
        g.get(1).add(new Edge(3, 7));

        g.get(2).add(new Edge(4, 3));

        g.get(3).add(new Edge(5, 1));

        g.get(4).add(new Edge(3, 2));
        g.get(4).add(new Edge(5, 5));

        dij(0, g, V);
    }
}
