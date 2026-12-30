import java.util.*;
public class PeakCounter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] meter = new long[n];
        for(int i = 0;i < n;i++){
            meter[i] = sc.nextLong();
        }

        int count = 1;
        long max = meter[0];
        for(int i = 1;i < n;i++){
            if(meter[i] > max){
                count++;
                max = meter[i];
            }
        }

        System.out.print(count);
    }
}
