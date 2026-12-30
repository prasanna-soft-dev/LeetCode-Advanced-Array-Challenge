import java.util.*;
class MicroserviceSubsetBudget {
    public static int count = 0;
    public static void backtrack(long[] budget, int i, long sum, int n, long k){
        if(i >= n){
            return;
        }

        sum += budget[i];
        if(sum == k){
            count++;
            return;
        }
        if(sum > k){
            return;
        }

        backtrack(budget, i+1, sum, n, k);
        sum -= budget[i];
        backtrack(budget, i+1, sum, n, k);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long k = sc.nextLong();
        long[] budget = new long[n];
        for(int i = 0;i < n;i++){
            budget[i] = sc.nextLong();
        }

        backtrack(budget, 0, 0, n, k);

        System.out.print(count);
    }

}
