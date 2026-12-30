import java.util.*;
public class LoadMonitor {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] logs = new long[n];
        for(int i = 0;i < n;i++){
            logs[i] = sc.nextLong();
        }

        Stack<Integer> s = new Stack<>();
        int[] result = new int[n];
        for(int i = n-1;i >= 0;i--){
            if(s.isEmpty()){
                result[i] = 0;
                s.push(i);
                continue;
            }

            while(!s.isEmpty() && logs[s.peek()] <= logs[i]){
                s.pop();
            }
            if(!s.isEmpty()){
                result[i] = s.peek() - i;
            }else{
                result[i] = 0;
            }
            s.push(i);
        }

        System.out.print(Arrays.toString(result));
    }
}
