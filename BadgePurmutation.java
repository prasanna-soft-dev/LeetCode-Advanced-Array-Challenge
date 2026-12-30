import java.util.*;
public class BadgePurmutation {
    public static List<List<Integer>> result;
    public static void backtrack(int[] arr, int i, List<Integer> cur, int n, Set<Integer> visited){
        if(i >= n){
            result.add(new ArrayList<>(cur));
            return;
        }



        for(int a : arr) {
            if (!visited.contains(a)) {
                cur.add(a);
                visited.add(a);
                backtrack(arr, i + 1, cur, n, visited);
                cur.remove(cur.size()-1);
                visited.remove(a);
            }
        }




    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i < n;i++){
            arr[i] = sc.nextInt();
        }

        result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        backtrack(arr, 0, new ArrayList<>(), n, visited);


        System.out.print(result);
    }
}
