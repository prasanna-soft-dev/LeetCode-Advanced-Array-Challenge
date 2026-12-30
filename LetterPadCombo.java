import java.util.*;
public class LetterPadCombo {
    public static Map<Integer, String> map = new HashMap<>();
    public static List<String> result;

    static{
        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");

    }

    public static void backtrack(String s, int i, StringBuilder sb){
        if(i >= s.length()){
            result.add(sb.toString());
            return;
        }

        String st = map.get(s.charAt(i) - '0');
        for(char c : st.toCharArray()){
            sb.append(c);
            backtrack(s, i+1, sb);
            sb.deleteCharAt(sb.length()-1);
        }

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        String s = sc.next();
        result = new ArrayList<>();

        backtrack(s, 0, new StringBuilder());


        System.out.print(result);
    }
}
