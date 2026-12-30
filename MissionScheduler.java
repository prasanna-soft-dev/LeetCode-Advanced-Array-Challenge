import java.util.*;
public class MissionScheduler {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();

        int[][] intervals = new int[n][2];
        for(int i = 0;i < n;i++){
            intervals[i][0] = sc.nextInt();
            intervals[i][1] = sc.nextInt();
        }

        Arrays.sort(intervals, (a,b) -> {
            if(a[1] != b[1]){
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0],b[0]);
        });

        List<int[]> no = new ArrayList<>();
        no.add(intervals[0]);
        for(int i = 1;i < n;i++){
            int[] last = no.get(no.size()-1);
            int[] cur = intervals[i];

            if(cur[0] >= last[1]){
                no.add(cur);
            }
        }

        System.out.print(no.size());
    }
}
