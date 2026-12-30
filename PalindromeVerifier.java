import java.util.*;
public class PalindromeVerifier {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        String s = sc.nextLine();

        int left = 0, right = s.length()-1;
        boolean isValid = true;
        while(left < right){
            while(left < right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }

            while(left < right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }

            if(left < right && Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){
                isValid = false;
                break;

            }
            left++;
            right--;
        }

        System.out.print(isValid ? "Yes" : "No");
    }
}
