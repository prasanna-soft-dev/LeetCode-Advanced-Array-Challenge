import java.util.*;
public class RescueNetwork {
    public static int minPath = Integer.MAX_VALUE;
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
        boolean[] visited = new boolean[n];
        dfs(s, g, d, 0, visited);

        System.out.print(minPath == Integer.MAX_VALUE ? -1 : minPath);
    }

    public static void dfs(int start, Map<Integer, List<Integer>> g, int des, int path, boolean[] visited){
        if(start == des){
            minPath = Math.min(minPath, path);
            return;
        }
        if(visited[start]){
            return;
        }
        if(g.get(start) == null){
            return;
        }
        path += 1;
        visited[start] = true;
        List<Integer> nei = g.get(start);
        for(int n : nei){
            dfs(n, g, des, path, visited);
        }
        visited[start] = false;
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
