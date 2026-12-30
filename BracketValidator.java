import java.util.*;
public class BracketValidator {
    public static List<String> result;
    public static void backtrack(int n,int open, int close, StringBuilder sb){
        if(sb.length() == 2 * n){
            result.add(sb.toString());
            return;
        }

        if(open < n){
            sb.append('(');
            open++;
            backtrack(n, open, close, sb);
            open--;
            sb.deleteCharAt(sb.length()-1);
        }

        if(close < open){
            sb.append(')');
            close++;
            backtrack(n, open, close, sb);
            close--;
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        result = new ArrayList<>();
        backtrack(n ,0, 0, new StringBuilder());

        System.out.print(result);
    }
}
