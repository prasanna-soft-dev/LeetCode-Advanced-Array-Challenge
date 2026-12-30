import java.util.*;

public class ShortestRouteBFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] maze = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                maze[i][j] = sc.nextInt();
            }
        }

        if (maze[0][0] == 0 || maze[n - 1][m - 1] == 0) {
            System.out.print(-1);
            return;
        }

        boolean[][] visited = new boolean[n][m];
        int[][] count = new int[n][m];
        for(int[] row : count){
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        count[0][0] = 1;

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0});
        visited[0][0] = true;
        while(!q.isEmpty()){
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];

            if(r == n-1 && c == m-1){
                break;
            }
            if(r+1 < n && maze[r+1][c] == 1 && !visited[r+1][c]){
                count[r+1][c] = Math.min(count[r+1][c], count[r][c]+1);
                q.offer(new int[]{r+1, c});
                visited[r+1][c] = true;
            }
            if(r-1 >= 0 && maze[r-1][c] == 1 && !visited[r-1][c]){
                count[r-1][c] = Math.min(count[r-1][c], count[r][c]+1);
                q.offer(new int[]{r-1, c});
                visited[r-1][c] = true;
            }
            if(c+1 < m && maze[r][c+1] == 1 && !visited[r][c+1]){
                count[r][c+1] = Math.min(count[r][c+1], count[r][c]+1);
                q.offer(new int[]{r, c+1});
                visited[r][c+1] = true;
            }
            if(c-1 >= 0 && maze[r][c-1] == 1 && !visited[r][c-1]){
                count[r][c-1] = Math.min(count[r][c-1], count[r][c]+1);
                q.offer(new int[]{r, c-1});
                visited[r][c-1] = true;
            }
        }
        System.out.print(count[n-1][m-1] == Integer.MAX_VALUE ? -1 : count[n-1][m-1]);

    }
}
