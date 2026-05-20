import java.util.Scanner;

public class KnapsackProcess {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 物品數量
        System.out.print("請輸入物品數量: ");
        int n = sc.nextInt();

        int[] weight = new int[n + 1];
        int[] value = new int[n + 1];

        // 輸入資料
        for (int i = 1; i <= n; i++) {

            System.out.println("\n第 " + i + " 個物品");

            System.out.print("重量: ");
            weight[i] = sc.nextInt();

            System.out.print("價值: ");
            value[i] = sc.nextInt();
        }

        // 背包容量
        System.out.print("\n請輸入背包容量: ");
        int W = sc.nextInt();

        // DP表格
        int[][] dp = new int[n + 1][W + 1];

        System.out.println("\n========== 計算過程 ==========");

        // 動態規劃
        for (int i = 1; i <= n; i++) {

            System.out.println("\n處理第 " + i + " 個物品");
            System.out.println("重量 = " + weight[i] + " 價值 = " + value[i]);

            for (int w = 0; w <= W; w++) {

                // 放不下
                if (weight[i] > w) {

                    dp[i][w] = dp[i - 1][w];

                    System.out.println(
                            "容量 " + w +
                                    " 放不下 -> 保持 " + dp[i][w]);
                }

                // 放得下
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

        // 顯示DP表格
        System.out.println("\n========== DP表格 ==========");

        for (int i = 0; i <= n; i++) {

            for (int w = 0; w <= W; w++) {

                System.out.printf("%4d", dp[i][w]);
            }

            System.out.println();
        }

        // 最大價值
        System.out.println("\n最大價值 = " + dp[n][W]);

        // 回推最佳選擇
        System.out.println("\n========== 最佳選擇 ==========");

        int w = W;

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                System.out.println(
                        "選擇物品 " + i +
                                " (重量=" + weight[i] +
                                ", 價值=" + value[i] + ")");

                w = w - weight[i];
            }
        }

        sc.close();
    }
}