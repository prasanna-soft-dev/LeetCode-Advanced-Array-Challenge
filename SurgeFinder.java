import java.util.*;
public class SurgeFinder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] log = new long[n];
        for(int i = 0;i < n;i++){
            log[i] = sc.nextLong();
        }

        Stack<Long> s = new Stack<>();
        long[] result = new long[n];
        for(int i = n-1;i >= 0;i--){


            while(!s.isEmpty() && s.peek() <= log[i]){
                s.pop();
            }

            if(s.isEmpty()){
                result[i] = -1;
            }else{
                result[i] = s.peek();
            }

            s.push(log[i]);
        }

        System.out.print(Arrays.toString(result));
    }
}
