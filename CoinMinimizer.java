import java.util.*;
public class CoinMinimizer {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] coins = new int[n];
        for(int i = 0;i < n;i++){
            coins[i] = sc.nextInt();
        }

        int[] dp = new int[k+1];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for(int c : coins){
            if(c <= k){
                dp[c] = 1;
            }
        }

        for(int i = 1;i <= k;i++){
            for(int c : coins){
                int comp = i - c;
                if(comp >= 0 && dp[comp] != -1){
                    if(dp[i] != -1){
                        dp[i] = Math.min(dp[i], dp[comp]+1);
                    }else{
                        dp[i] = dp[comp]+1;
                    }
                }
            }
        }

        System.out.println(dp[k]);
        System.out.print(Arrays.toString(dp));
    }
}
