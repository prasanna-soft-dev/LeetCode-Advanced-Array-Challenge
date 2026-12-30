import java.util.*;
public class CycleDetector {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] e = new int[m][2];
        for(int i = 0;i < m;i++){
            e[i][0] = sc.nextInt();
            e[i][1] = sc.nextInt();
        }
        Map<Integer, List<Integer>> g = new HashMap<>();
        int[] indegree = new int[n];
        for(int[] i : e){
            int u = i[0];
            int v = i[1];

            List<Integer> l = g.getOrDefault(u, new ArrayList<>());
            l.add(v);
            indegree[v]++;
            g.put(u, l);
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i < n;i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        int complete = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            complete++;
            for(int nei : g.getOrDefault(node, new ArrayList<>())){
                indegree[nei]--;
                if(indegree[nei] == 0){
                    q.offer(nei);
                }
            }
        }
        System.out.print(complete == n ? "Yes" : "No");
    }
}
