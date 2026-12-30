import java.util.*;
public class SlidingLoadAverage {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int k = sc.nextInt();

        long[] load = new long[n];
        for(int i = 0;i < n;i++){
            load[i] = sc.nextLong();
        }

        int left = 0;
        long max = Long.MIN_VALUE;
        long sum = 0L;
        for(int right = 0;right < n;right++){
            sum += load[right];

            if(right - left + 1 == k){
                max = Math.max(max, sum);
                sum -= load[left++];
            }
        }

        System.out.print(max);
    }
}
