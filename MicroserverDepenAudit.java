import java.util.*;
public class MicroserverDepenAudit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();
        Map<Integer, List<Integer>> g = new HashMap<>();
        int[] indegree = new int[n+1];

        for(int i = 0;i < m;i++){
            int u = sc.nextInt();
            int v = sc.nextInt();

            List<Integer> l = g.getOrDefault(u, new ArrayList<>());
            l.add(v);
            g.put(u, l);

            indegree[v]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 1;i <= n;i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        int complete = 0;
        while(!q.isEmpty()){
            int u = q.poll();
            List<Integer> l = g.get(u);

            complete++;
            if(l == null){
                continue;
            }

            for(int r : l){
                indegree[r]--;
                if(indegree[r] == 0){
                    q.offer(r);
                }
            }
        }




        System.out.print(complete == n ? "Yes" : "No");
    }
}
