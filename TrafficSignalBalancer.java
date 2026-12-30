import java.util.*;
public class TrafficSignalBalancer {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i < n;i++){
            arr[i] = sc.nextInt();
        }

        int l = 0;
        int m = 0;
        int h = n-1;

        while(m <= h){
            if(arr[m] == 0){
                int temp = arr[l];
                arr[l] = arr[m];
                arr[m] = temp;
                l++;
                m++;
            }
            else if(arr[m] == 1){
                m++;
            }else{
                int temp = arr[h];
                arr[h] = arr[m];
                arr[m] = temp;
                m++;
                h--;
            }
        }

        System.out.print(Arrays.toString(arr));
    }
}
