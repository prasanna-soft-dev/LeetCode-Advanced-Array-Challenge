import java.util.*;
public class AmplifierGrid {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] grid = new int[n][m];
        int active = 0;
        for(int i = 0;i < n;i++){
            for(int j = 0;j < m;j++){
                grid[i][j] = sc.nextInt();
                if(grid[i][j] == 1){
                    active++;
                }
            }
        }
        if(active == 0){
            System.out.print(0);
            return;
        }
        boolean[][] visited = new boolean[n][m];
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0;i < n;i++){
            for(int j = 0;j < m;j++){

                if(grid[i][j] == 2){
                    q.offer(new int[]{i, j});
                }
            }
        }

        int min = 0;
        while(!q.isEmpty() && active > 0){
            int size = q.size();
            min++;
            for(int i = 0; i < size;i++){
                int[] pos = q.poll();
                int r = pos[0];
                int c = pos[1];
                if(r+1 < n && grid[r+1][c] == 1 && !visited[r+1][c]){
                    q.offer(new int[]{r+1, c});
                    visited[r+1][c] = true;
                    active--;
                }
                if(r-1 >= 0 && grid[r-1][c] == 1 && !visited[r-1][c] ){
                    q.offer(new int[]{r-1, c});
                    visited[r-1][c] = true;
                    active--;
                }
                if(c+1 < m && grid[r][c+1] == 1 && !visited[r][c+1]){
                    q.offer(new int[]{r, c+1});
                    visited[r][c+1] = true;
                    active--;
                }
                if(c-1 >= 0 && grid[r][c-1] == 1 && !visited[r][c-1]){
                    q.offer(new int[]{r, c-1});
                    visited[r][c-1] = true;
                    active--;
                }

            }

        }


        System.out.println(active == 0 ? min : -1);
    }

}
