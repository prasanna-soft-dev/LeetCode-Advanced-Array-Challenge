import java.util.*;
public class LongestBalancedSequence {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        String s = sc.next();
        Map<Integer, Integer> index = new HashMap<>();
        index.put(0, -1);

        int balance = 0;
        int maxLen = 0;
        for(int i = 0;i < n;i++){
            char c = s.charAt(i);
            if(c == '1'){
                balance++;
            }else{
                balance--;
            }

            if(index.containsKey(balance)){
                int len = i - index.get(balance);
                maxLen = Math.max(maxLen , len);
            }else{
                index.put(balance, i);
            }
        }

        System.out.print(maxLen);
    }
}
