import java.util.*;
public class FrequencyLeader {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        String s = sc.next();

        int[] freq = new int[26];
        int max = Integer.MIN_VALUE;
        char ch = ' ';
        for(char c : s.toCharArray()){
            freq[c - 'a']++;
            if(freq[c - 'a'] > max){
                ch = c;
                max = freq[c - 'a'];
            }
            if(freq[c - 'a'] == max){
                if(c < ch){
                    ch = c;
                }
            }
        }


        System.out.print(ch);
    }
}
