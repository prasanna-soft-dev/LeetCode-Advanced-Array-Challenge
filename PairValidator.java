import java.util.*;
public class PairValidator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] wave = new long[n];
        for(int i = 0;i < n;i++){
            wave[i] = sc.nextLong();
        }

        int l = 0, r = n-1;
        while(l < r){
            int m = l + (r-l)/2;
            if(m % 2 == 1){
                m--;
            }

            if(wave[m] == wave[m+1]){
                l = m+2;
            }else{
                r = m;
            }
        }
        System.out.print(wave[l]);
    }
}
