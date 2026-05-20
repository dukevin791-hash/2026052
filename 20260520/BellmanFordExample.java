import java.util.*;

public class BellmanFordExample {

    static class Edge {

        int src, dest, weight;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }

    public static void main(String[] args) {

        int V = 5;

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, -1));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 3, 2));
        edges.add(new Edge(1, 4, 2));
        edges.add(new Edge(3, 2, 5));
        edges.add(new Edge(3, 1, 1));
        edges.add(new Edge(4, 3, -3));

        int[] dist = new int[V];

        Arrays.fill(dist, 99999);

        dist[0] = 0;

        System.out.println("Bellman-Ford 過程:");

        // V-1 次鬆弛
        for (int i = 1; i < V; i++) {

            System.out.println(
                    "\n第 " + i + " 次更新");

            for (Edge e : edges) {

                if (dist[e.src] != 99999 &&
                        dist[e.src] + e.weight < dist[e.dest]) {

                    System.out.println(
                            "更新 " + e.dest +
                                    ": " + dist[e.dest] +
                                    " -> " +
                                    (dist[e.src] + e.weight));

                    dist[e.dest] = dist[e.src] + e.weight;
                }
            }
        }

        System.out.println("\n最短距離:");

        for (int i = 0; i < V; i++) {

            System.out.println(
                    "0 -> " + i +
                            " = " + dist[i]);
        }
    }
}