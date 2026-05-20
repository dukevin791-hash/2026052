import java.util.*;

/*
====================================================
演算法整合系統
1. Knapsack
2. BFS
3. Dijkstra
4. Bellman-Ford
====================================================
*/

public class AlgorithmSystem {

    static Scanner sc = new Scanner(System.in);

    // ====================================================
    // 主程式
    // ====================================================

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==============================");
            System.out.println("   演算法系統");
            System.out.println("==============================");
            System.out.println("1. Knapsack");
            System.out.println("2. BFS");
            System.out.println("3. Dijkstra");
            System.out.println("4. Bellman-Ford");
            System.out.println("5. 離開");
            System.out.println("==============================");

            System.out.print("請選擇功能: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    knapsack();
                    break;

                case 2:
                    bfs();
                    break;

                case 3:
                    dijkstra();
                    break;

                case 4:
                    bellmanFord();
                    break;

                case 5:
                    System.out.println("程式結束");
                    return;

                default:
                    System.out.println("輸入錯誤");
            }
        }
    }

    // ====================================================
    // 1. Knapsack
    // ====================================================

    public static void knapsack() {

        System.out.println("\n========== Knapsack ==========");

        System.out.print("請輸入物品數量: ");
        int n = sc.nextInt();

        int[] weight = new int[n + 1];
        int[] value = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            System.out.println("\n第 " + i + " 個物品");

            System.out.print("重量: ");
            weight[i] = sc.nextInt();

            System.out.print("價值: ");
            value[i] = sc.nextInt();
        }

        System.out.print("\n請輸入背包容量: ");
        int W = sc.nextInt();

        int[][] dp = new int[n + 1][W + 1];

        System.out.println("\n========== 計算過程 ==========");

        for (int i = 1; i <= n; i++) {

            for (int w = 0; w <= W; w++) {

                if (weight[i] > w) {

                    dp[i][w] = dp[i - 1][w];

                    System.out.println(
                            "容量 " + w +
                                    " 放不下 -> " +
                                    dp[i][w]);
                }

                else {

                    int notTake = dp[i - 1][w];

                    int take = value[i] +
                            dp[i - 1][w - weight[i]];

                    dp[i][w] = Math.max(notTake, take);

                    System.out.println(
                            "容量 " + w +
                                    " 不拿=" + notTake +
                                    " 拿=" + take +
                                    " -> 選 " + dp[i][w]);
                }
            }
        }

        System.out.println("\n最大價值 = " + dp[n][W]);

        int w = W;

        System.out.println("\n最佳選擇:");

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                System.out.println(
                        "選擇物品 " + i);

                w -= weight[i];
            }
        }
    }

    // ====================================================
    // 2. BFS
    // ====================================================

    public static void bfs() {

        System.out.println("\n========== BFS ==========");

        int V = 6;

        LinkedList<Integer>[] graph = new LinkedList[V];

        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            graph[i] = new LinkedList<>();
        }

        // 建圖
        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);
        graph[1].add(4);
        graph[2].add(5);

        Queue<Integer> queue = new LinkedList<>();

        visited[0] = true;

        queue.add(0);

        System.out.println("\n搜尋過程:");

        while (!queue.isEmpty()) {

            int node = queue.poll();

            System.out.println(
                    "拜訪節點: " + node);

            for (int next : graph[node]) {

                if (!visited[next]) {

                    visited[next] = true;

                    queue.add(next);

                    System.out.println(
                            "加入 Queue -> " + next);
                }
            }

            System.out.println(
                    "目前 Queue: " + queue);
        }
    }

    // ====================================================
    // 3. Dijkstra
    // ====================================================

    public static void dijkstra() {

        System.out.println("\n========== Dijkstra ==========");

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

        Arrays.fill(dist, 99999);

        dist[0] = 0;

        for (int i = 0; i < V - 1; i++) {

            int u = -1;
            int min = 99999;

            // 找最小
            for (int j = 0; j < V; j++) {

                if (!visited[j] &&
                        dist[j] < min) {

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
                            "更新 " + v +
                                    ": " +
                                    dist[v] +
                                    " -> " +
                                    (dist[u] + graph[u][v]));

                    dist[v] = dist[u] + graph[u][v];
                }
            }

            System.out.println(
                    "dist = " +
                            Arrays.toString(dist));
        }

        System.out.println("\n最短距離:");

        for (int i = 0; i < V; i++) {

            System.out.println(
                    "0 -> " + i +
                            " = " + dist[i]);
        }
    }

    // ====================================================
    // 4. Bellman-Ford
    // ====================================================

    static class Edge {

        int src;
        int dest;
        int weight;

        Edge(int s, int d, int w) {

            src = s;
            dest = d;
            weight = w;
        }
    }

    public static void bellmanFord() {

        System.out.println(
                "\n========== Bellman-Ford ==========");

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

        // V-1 次更新
        for (int i = 1; i < V; i++) {

            System.out.println(
                    "\n第 " + i + " 次更新");

            for (Edge e : edges) {

                if (dist[e.src] != 99999 &&
                        dist[e.src] + e.weight < dist[e.dest]) {

                    System.out.println(
                            "更新 " +
                                    e.dest +
                                    ": " +
                                    dist[e.dest] +
                                    " -> " +
                                    (dist[e.src] + e.weight));

                    dist[e.dest] = dist[e.src] + e.weight;
                }
            }

            System.out.println(
                    "dist = " +
                            Arrays.toString(dist));
        }

        System.out.println("\n最短距離:");

        for (int i = 0; i < V; i++) {

            System.out.println(
                    "0 -> " + i +
                            " = " + dist[i]);
        }
    }
}