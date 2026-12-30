import java.util.*;
public class PairMatcher {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int t = sc.nextInt();

        int[] wallet = new int[n];

        for(int i = 0;i < n;i++){
            wallet[i] = sc.nextInt();
        }

        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0;i < n;i++){
            int w = wallet[i];
            int comp = t - w;

            if(map.containsKey(comp)){
                System.out.print(Arrays.toString(new int[]{map.get(comp), i}));
                return;
            }
            map.put(w, i);
        }

        System.out.print(Arrays.toString(new int[]{-1 ,-1}));
    }
}
