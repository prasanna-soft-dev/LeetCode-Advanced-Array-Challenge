import java.util.*;
public class RiskPartition {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int total = 0;
        int[] risk = new int[n];
        for(int i = 0;i < n;i++){
            risk[i] = sc.nextInt();
            total += risk[i];
        }

        if(total % 2 != 0){
            System.out.print("No");
            return;
        }

        int target = total / 2;
        boolean[][] dp = new boolean[n+1][target+1];
        for(int i = 0;i <= n;i++){
            dp[i][0] = true;
        }

        for(int i = 1;i <= n;i++){
            for(int j = 1;j <= target;j++){
                dp[i][j] = dp[i-1][j];

                if(j >= risk[i-1]){
                    dp[i][j] |= dp[i-1][j - risk[i-1]];
                }
            }
        }


        System.out.print(dp[n][target] ? "Yes" : "No");
    }
}
