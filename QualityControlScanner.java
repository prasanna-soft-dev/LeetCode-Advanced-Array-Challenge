import java.util.*;
public class QualityControlScanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] arr = new long[n];
        for(int i = 0;i < n;i++){
            arr[i] = sc.nextLong();
        }

        long sum = 0;
        long max = Long.MIN_VALUE;

        for(long a : arr){
            sum += a;

            max = Math.max(max, sum);
            if(sum < 0){
                sum = 0;
            }
        }

        System.out.print(max);
    }
}
