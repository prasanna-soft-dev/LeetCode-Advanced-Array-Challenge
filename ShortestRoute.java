import java.util.*;
public class ShortestRoute {
    public static int min = Integer.MAX_VALUE;
    public static void dfs(int cr, int cc, int[][] maze, boolean[][] visited, int r, int c, int count){
        if(cr < 0 || cr >= r || cc < 0 || cc >= c || maze[cr][cc] == 0 || visited[cr][cc]){
            return;
        }

        count += 1;
        visited[cr][cc] = true;
        if(cr == r-1 && cc == c-1){
            min = Math.min(min, count);
            visited[cr][cc] = false;
            return;
        }


        dfs(cr+1, cc, maze, visited, r, c, count);
        dfs(cr-1, cc, maze, visited, r, c, count);
        dfs(cr, cc+1, maze, visited, r, c, count);
        dfs(cr, cc-1, maze, visited, r, c, count);

        visited[cr][cc] = false;
        count -= 1;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] maze = new int[n][m];
        for(int i = 0;i < n;i++){
            for(int j = 0;j < m;j++){
                maze[i][j] = sc.nextInt();
            }
        }

        if(maze[0][0] == 0 || maze[n-1][m-1] == 0){
            System.out.print(-1);
            return;
        }

        boolean[][] visited = new boolean[n][m];
        dfs(0, 0, maze,visited, n, m, 0);

        System.out.print(min == Integer.MAX_VALUE ? -1 : min);
    }
}
