import java.util.*;
public class StairCase {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int[] cost = new int[n];
        for(int i = 0;i < n;i++){
            cost[i] = sc.nextInt();
        }
        int first = cost[0];
        int second = cost[1];

        for(int i = 2;i < n;i++){
            int third = Math.min(second + cost[i], first + cost[i]);
            first = second;
            second = third;
        }

        System.out.print(Math.min(first, second));
    }
}
