import java.util.*;
public class PlatformPlanner {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        long[][] timing = new long[n][2];
        for(int i = 0;i < n;i++){
            timing[i][0] = sc.nextLong();
            timing[i][1] = sc.nextLong();
        }

        Arrays.sort(timing, (a,b) -> {
            if(a[0] != b[0]){
                return Long.compare(a[0], b[0]);
            }
            return Long.compare(a[1], b[1]);
        });

        int platform = 0;
        int free = 0;
        PriorityQueue<Long> pq = new PriorityQueue<>();

        for(int i = 0;i < n;i++){
            long arrival = timing[i][0];
            long departure = timing[i][1];

            if(platform == 0){
                platform++;
                pq.offer(departure);
                continue;
            }

            while(!pq.isEmpty() && pq.peek() < arrival){
                pq.poll();
                free++;
            }
            if(free == 0){
                platform++;
                pq.offer(departure);

            }else{
                pq.offer(departure);
                free--;
            }
        }

        System.out.print(platform);
    }
}
