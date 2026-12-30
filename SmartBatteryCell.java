import java.util.*;
public class SmartBatteryCell {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int t = sc.nextInt();
        int[] rating = new int[n];
        for(int i = 0;i < n;i++){
            rating[i] = sc.nextInt();
        }

        int[] dp = new int[t+1];
        Arrays.fill(dp, -1);
        for(int r : rating){
            if(r <= t){
                dp[r] = 1;
            }
        }
        dp[0] = 0;
        for(int i = 1;i <= t;i++){
            for(int r : rating){
                int comp = i - r;
                if(comp >= 0 && dp[comp] != -1){
                    if(dp[i] == -1){
                        dp[i] = dp[comp] + 1;
                    }else{
                        dp[i] = Math.min(dp[i], dp[comp]+1);
                    }
                }
            }
        }

        System.out.print(dp[t]);
    }
}
