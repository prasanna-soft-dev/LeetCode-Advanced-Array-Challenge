import java.util.*;
public class MissingNumberInScroll {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();

        long curTotal = 0;
        for(int i = 0;i < n;i++){
            curTotal += sc.nextInt();
        }


        int m = n+1;
        long total = (long) m * (m+1)/2;

        System.out.print(total - curTotal);
    }
}
