import java.util.*;
public class HopCounter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] con = new int[m][2];
        for(int i = 0;i < m;i++){
            con[i][0] = sc.nextInt();
            con[i][1] = sc.nextInt();
        }

        //bidirectional
        Map<Integer, List<Integer>> g = new HashMap<>();

        for(int[] i : con){
            int u = i[0];
            int v = i[1];

            List<Integer> l1 = g.getOrDefault(u, new ArrayList<>());
            List<Integer> l2 = g.getOrDefault(v, new ArrayList<>());

            l1.add(v);
            l2.add(u);
            g.put(u, l1);
            g.put(v, l2);
        }

        Queue<Integer> q = new LinkedList<>();
        q.offer(1);
        int hop = 0;
        int[] count = new int[n+1];
        while(!q.isEmpty()){

            int cur = q.poll();
            if(cur == n){
                break;
            }

            if(g.get(cur) == null){
                continue;
            }

            for(int node : g.get(cur)){
                if(count[node] == 0){
                    q.offer(node);
                    count[node] = count[cur] + 1;
                }
            }


        }

        System.out.print(count[n] == 0 ? -1 : count[n]);
    }
}
