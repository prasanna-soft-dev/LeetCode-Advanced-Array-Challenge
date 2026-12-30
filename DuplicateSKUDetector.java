import java.util.*;
public class DuplicateSKUDetector {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[] arr = new long[n];
        Map<Long, Integer> pos = new HashMap<>();
        Long first = -1L;

        for(int i = 0;i < n;i++){
            arr[i] = sc.nextLong();
            if(!pos.containsKey(arr[i])){
                pos.put(arr[i], i);
            }else{
                if(first == -1L){
                    first = arr[i];
                }else{
                    if(pos.get(first) > pos.get(arr[i])){
                        first = arr[i];
                    }
                }
            }
        }

        System.out.print(first);

    }
}
