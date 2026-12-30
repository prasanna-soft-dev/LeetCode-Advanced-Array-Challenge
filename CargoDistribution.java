import java.util.*;
public class CargoDistribution {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int d = sc.nextInt();

        long[] weight = new long[n];
        for(int i = 0;i < n;i++){
            weight[i] = sc.nextInt();
        }

        long maxWeight = 0;
        long totalWeight = 0;

        for(long w : weight){
            maxWeight = Math.max(maxWeight,  w);
            totalWeight += w;
        }

        long left = maxWeight, right = totalWeight;
        // 3 2 2 4 1
        // 3
        while(left < right){
            long mid = left + (right - left) / 2;
            int days  = 0;
            long cur = 0;
            for(int i = 0;i < n;i++){
                cur += weight[i];
                if(cur == mid) {
                    cur = 0;
                    days++;
                }else if(cur > mid){
                    days++;
                    cur = weight[i];
                }
            }
            if(cur > 0){
                days++;
            }

            if(days <= d ){
                right = mid;
            }else{
                left = mid+1;
            }


        }


        System.out.print(right);
    }
}
