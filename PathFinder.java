import java.util.*;
public class PathFinder {
    public static List<String> result;
    public static void backtrack(int cr, int cc, int[][] tunnel, boolean[][] visited,StringBuilder sb, int n){
        if(cr < 0 || cr >= n || cc < 0 || cc >= n || tunnel[cr][cc] == 0 || visited[cr][cc]){
            return;
        }

        if(cr == n-1 && cc == n-1){
            result.add(sb.toString());
            return;
        }
        visited[cr][cc] = true;
        if(cr+1 < n && tunnel[cr+1][cc] == 1){
            sb.append('D');
            backtrack(cr+1, cc, tunnel,visited, sb, n);

            sb.deleteCharAt(sb.length()-1);
        }

        if(cc-1 >= 0 && tunnel[cr][cc-1] == 1){
            sb.append('L');
            backtrack(cr, cc-1, tunnel,visited, sb, n);

            sb.deleteCharAt(sb.length()-1);
        }
        if(cc+1 < n && tunnel[cr][cc+1] == 1){
            sb.append('R');
            backtrack(cr, cc+1, tunnel,visited, sb, n);

            sb.deleteCharAt(sb.length()-1);
        }
        if(cr-1 >= 0 && tunnel[cr-1][cc] == 1){
            sb.append('U');
            backtrack(cr-1, cc, tunnel,visited, sb, n);

            sb.deleteCharAt(sb.length()-1);
        }




        visited[cr][cc] = false;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int[][] tunnel = new int[n][n];

        for(int i = 0;i < n;i++){
            for(int j = 0;j < n;j++){
                tunnel[i][j] = sc.nextInt();
            }
        }

        result = new ArrayList<>();
        boolean[][] visited = new boolean[n][n];
        backtrack(0, 0, tunnel, visited,new StringBuilder(), n);
        System.out.print(result.size() == 0 ? "NONE" : result);
    }
}
