import java.util.*;

public class RescueNetworkBFS {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();
        int s = sc.nextInt();//start

        int[][] maze = new int[m][2];
        for(int i = 0;i < m;i++){
            maze[i][0] = sc.nextInt();
            maze[i][1] = sc.nextInt();
        }

        int d = sc.nextInt();//destination
        Map<Integer, List<Integer>> g = new HashMap<>();
        buildGraph(g, maze);
        Queue<Integer> q = new LinkedList<>();
        q.offer(s);

        int[] distance = new int[n+1];
        Arrays.fill(distance, -1);
        distance[s] = 0;

        while(!q.isEmpty()){
            int node = q.poll();

            if(node == d){
                System.out.print(distance[node]);
                return;
            }
            List<Integer> path = g.getOrDefault(node, new ArrayList<>());
            for(int p : path){
                if(distance[p] == -1){
                    distance[p] = distance[node] + 1;
                    q.offer(p);
                }
            }
        }

        System.out.print(-1);
    }

    public static void buildGraph(Map<Integer, List<Integer>> g, int[][] maze){
        for(int[] m : maze){
            int u = m[0];
            int v = m[1];

            List<Integer> l = g.getOrDefault(u, new ArrayList<>());
            List<Integer> l2 = g.getOrDefault(v, new ArrayList<>());

            l.add(v);
            l2.add(u);

            g.put(u, l);
            g.put(v, l2);
        }
    }
}
