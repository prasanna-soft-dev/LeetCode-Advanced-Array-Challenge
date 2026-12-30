import java.util.*;
public class ZeroBalanceSegment {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        Map<Long, Integer> map = new HashMap<>();
        map.put(0L, -1);
        long prefix = 0L;
        int max = 0;
        for(int i = 0;i < n;i++){
            prefix += sc.nextLong();

            if(map.containsKey(prefix)){
                int len = i - map.get(prefix);
                max = Math.max(max, len);
            }else{
                map.put(prefix, i);
            }
        }

        System.out.print(max);
    }
}
