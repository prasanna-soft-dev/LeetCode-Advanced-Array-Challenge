import java.util.*;
public class AlternatePanelPicker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] panel = new long[n];
        for(int i = 0;i < n;i++){
            panel[i] = sc.nextLong();
        }
        long taken = panel[0];
        long notTaken = 0L;

        for(int i = 1;i < n;i++){
            long curTaken = notTaken + panel[i];
            long curNotTaken = Math.max(taken, notTaken);

            taken = curTaken;
            notTaken = curNotTaken;
        }

        System.out.print(Math.max(taken, notTaken));
    }
}
