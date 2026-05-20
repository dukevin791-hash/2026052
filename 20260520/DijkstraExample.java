import java.util.*;

public class DijkstraExample {

    static final int INF = 99999;

    public static void main(String[] args) {

        int V = 5;

        int[][] graph = {
                { 0, 10, 3, 0, 0 },
                { 0, 0, 1, 2, 0 },
                { 0, 4, 0, 8, 2 },
                { 0, 0, 0, 0, 7 },
                { 0, 0, 0, 9, 0 }
        };

        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, INF);

        dist[0] = 0;

        System.out.println("Dijkstra 過程:");

        for (int i = 0; i < V - 1; i++) {

            int u = -1;
            int min = INF;

            // 找最小距離
            for (int j = 0; j < V; j++) {

                if (!visited[j] && dist[j] < min) {

                    min = dist[j];
                    u = j;
                }
            }

            visited[u] = true;

            System.out.println(
                    "\n選擇節點: " + u);

            // 更新距離
            for (int v = 0; v < V; v++) {

                if (graph[u][v] != 0 &&
                        !visited[v] &&
                        dist[u] + graph[u][v] < dist[v]) {

                    System.out.println(
                            "更新節點 " + v +
                                    ": " + dist[v] +
                                    " -> " +
                                    (dist[u] + graph[u][v]));

                    dist[v] = dist[u] + graph[u][v];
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