import java.util.*;
public class SortedCheckInRotation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[]  arr = new long[n];
        for(int i = 0;i < n;i++){
            arr[i] = sc.nextInt();
        }
        int count = 0;

        for(int i = 1;i < n;i++){
            if(arr[i] < arr[i-1]){
                count++;
            }
        }

        if(arr[0] < arr[n-1]){
            count++;
        }

        System.out.print(count == 1 || count == 0 ? "Yes" : "No");
    }
}
