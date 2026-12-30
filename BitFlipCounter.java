import java.util.*;
public class BitFlipCounter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        long a = sc.nextLong();
        long b = sc.nextLong();
        long count = 0L;
        while(a > 0 && b > 0){
            int x = (int) a % 2;
            int y = (int) b % 2;

            if((x ^ y) == 1){
                count++;
            }
            a /= 2;
            b /= 2;
        }

        while(a > 0){
            int x = (int) a % 2;
            if((x ^ 0) == 1){
                count++;
            }
            a/=2;
        }

        while(b > 0){
            int x = (int) b % 2;
            if((x ^ 0) == 1){
                count++;
            }
            b /=2;
        }



        System.out.print(count);
    }
}
