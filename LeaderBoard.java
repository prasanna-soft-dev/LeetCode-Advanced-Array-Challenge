import java.util.*;
public class LeaderBoard {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] board = new long[n];
        for(int i = 0;i < n;i++){
            board[i] = sc.nextLong();
        }

        List<Long> result = new ArrayList<>();
        result.add(board[n-1]);
        long leader = board[n-1];
        for(int i = n-2;i >= 0;i--){
            if(board[i] >= leader){
                result.add(board[i]);
                leader = board[i];
            }
        }

        Collections.reverse(result);

        System.out.print(result);
    }
}
