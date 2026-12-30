import java.util.*;
public class BudgetKnapsack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int wCap = sc.nextInt();
        int[] weights = new int[n];
        long[] values = new long[n];
        for (int i = 0; i < n; i++) weights[i] = sc.nextInt();
        for (int i = 0; i < n; i++) values[i] = sc.nextLong();

        long[] dp = new long[wCap + 1];
        for (int i = 0; i < n; i++) {
            int wt = weights[i];
            long val = values[i];
            for (int c = wCap; c >= wt; c--) {
                dp[c] = Math.max(dp[c], dp[c - wt] + val);
            }
        }

        System.out.println(dp[wCap]);
        sc.close();
    }
}
