import java.util.*;
public class WarehousePicksDP {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] wareHouse = new long[n];
        for(int i = 0;i < n;i++){
            wareHouse[i] = sc.nextLong();
        }

        long taken = wareHouse[0];
        long notTaken = 0L;

        for(int i = 1;i < n;i++){
            long curTake = notTaken + wareHouse[i];
            long curNotTaken = Math.max(taken, notTaken);

            taken = curTake;
            notTaken = curNotTaken;
        }

        System.out.print(Math.max(taken, notTaken));
    }
}
