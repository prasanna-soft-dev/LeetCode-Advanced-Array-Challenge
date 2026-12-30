import java.util.*;
public class BracketValidatorLen {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();

        String s = sc.next();
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        int max = 0;
        for(int i = 0;i < n;i++){
            char c = s.charAt(i);
            if(c == ')' && st.peek() != -1 && s.charAt(st.peek()) == '('){
                st.pop();
                max = Math.max(max, i - st.peek());
            }else{
                st.push(i);
            }
        }

        System.out.print(max);
    }
}
