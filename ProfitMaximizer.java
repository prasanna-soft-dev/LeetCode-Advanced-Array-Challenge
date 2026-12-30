import java.util.*;
public class ProfitMaximizer {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] price = new long[n];
        for(int i = 0;i < n;i++){
            price[i] = sc.nextLong();
        }

        long max = 0L;
        long right = 0L;
        for(int i = n-1;i >= 0;i--){
            if(right > price[i]){
                max = Math.max(max, right - price[i]);
            }
            right = Math.max(right, price[i]);
        }

        System.out.print(max);
    }
}
