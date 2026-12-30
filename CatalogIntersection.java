import java.util.*;
public class CatalogIntersection {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();

        long[] ca = new long[n];
        for(int i = 0;i < n;i++){
            ca[i] = sc.nextLong();
        }
        long[] cb = new long[m];
        for(int i = 0;i < m;i++){
            cb[i] = sc.nextLong();
        }

        Set<Long> cal = new HashSet<>();
        for(long l : ca){
            cal.add(l);
        }

        Set<Long> result = new TreeSet<>();
        for(long l : cb){
            if(cal.contains(l)){
                result.add(l);
            }
        }

        System.out.print(result);
    }
}
