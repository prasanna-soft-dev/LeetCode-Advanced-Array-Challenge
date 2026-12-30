import java.util.*;
public class AlertDecoder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        String s = sc.next();

        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);
        int left = 0;
        int max = -1;
        for(int right = 0;right < n;right++){
            char c = s.charAt(right);
            int i = (int) c - 'a';

            if(lastSeen[i] == -1){
                lastSeen[i] = right;
            }else{
                if(lastSeen[i] >= left){
                    left = lastSeen[i] + 1;
                    lastSeen[i] = right;
                }else{
                    lastSeen[i] = right;
                }
            }
            max = Math.max(max, right-left+1);

        }

        System.out.print(max);
    }
}
