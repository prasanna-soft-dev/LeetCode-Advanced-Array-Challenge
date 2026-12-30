import java.util.*;
public class DeliveryCounter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] mat = new int[r][c];
        for(int i = 0;i < r;i++){
            for(int j = 0;j < c;j++){
                mat[i][j] = sc.nextInt();
            }
        }

        int mod = 1_000_000_007;
        int[][] dp = new int[r][c];

        for(int i = 0;i < r;i++){
            for(int j = 0;j < c;j++){
                if(mat[i][j] == 0){
                    if(i == 0 && j== 0){
                        dp[i][j] = 1;
                        continue;
                    }
                    long ways = 0;
                    if(j-1 >= 0 && dp[i][j-1] != 0){
                        ways += dp[i][j-1];
                    }
                    if(i-1 >= 0 && dp[i-1][j] != 0){
                        ways += dp[i-1][j];
                    }

                    dp[i][j] = (int)(ways % mod);
                }
            }
        }
        System.out.print(dp[r-1][c-1]);
    }
}
