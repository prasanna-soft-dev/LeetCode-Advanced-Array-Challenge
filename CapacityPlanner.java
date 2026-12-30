import java.util.*;
public class CapacityPlanner {
    public static boolean canDeliver(long[] weight, long mid, int d){
        int days = 1;
        long cur = 0;
        for(long w : weight){
            if((cur + w) > mid){
                days++;
                cur = w;

                if(days > d){
                    return false;
                }
            }else{
                cur += w;
            }
        }

        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int d = sc.nextInt();
        long[] weight = new long[n];
        long low = Long.MIN_VALUE;
        long high = 0L;
        for(int i = 0;i < n;i++){
            weight[i] = sc.nextLong();
            low = Math.max(low, weight[i]);
            high += weight[i];
        }

        while(low < high){
            long mid = low + (high - low)/2;

            if(canDeliver(weight, mid, d)){
                high = mid;
            }else{
                low = mid+1;
            }
        }



        System.out.print(low);
    }

}
