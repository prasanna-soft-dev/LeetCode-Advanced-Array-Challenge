import java.util.*;
public class BinaryLocator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int k = sc.nextInt();

        long[] arr = new long[n];
        for(int i = 0;i < n;i++){
            arr[i] = sc.nextLong();
        }

        int start = -1;
        int end = -1;

        int l = 0, r = n-1;

        while(l <= r){
            int m = l + (r - l)/2;

            if(arr[m] == k){
                start = m;
                r = m-1;
            }else if(arr[m] > k){
                r = m-1;
            }else{
                l = m+1;
            }
        }

        l = 0;
        r = n-1;
        while(l <= r){
            int m = l + (r - l)/2;

            if(arr[m] == k){
                end = m;
                l = m+1;
            }else if(arr[m] > k){
                r = m-1;
            }else{
                l = m+1;
            }
        }


        System.out.print(start + " " + end);
    }
}
