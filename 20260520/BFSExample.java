import java.util.*;

public class BFSExample {

    static LinkedList<Integer>[] graph;
    static boolean[] visited;

    public static void bfs(int start) {

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        System.out.println("BFS 搜尋過程:");

        while (!queue.isEmpty()) {

            int node = queue.poll();

            System.out.println("拜訪節點: " + node);

            for (int next : graph[node]) {

                if (!visited[next]) {

                    visited[next] = true;

                    queue.add(next);

                    System.out.println(
                            "  加入佇列 -> " + next);
                }
            }
        }
    }

    public static void main(String[] args) {

        int V = 6;

        graph = new LinkedList[V];
        visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            graph[i] = new LinkedList<>();
        }

        // 建圖
        graph[0].add(1);
        graph[0].add(2);
        graph[1].add(3);
        graph[1].add(4);
        graph[2].add(5);

        bfs(0);
    }
}