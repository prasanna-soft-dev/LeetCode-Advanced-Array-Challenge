import java.util.*;
class DSU{
    private int[] parent;
    private Set<Integer> group;

    public DSU(int n){
        this.parent = new int[n+1];
        this.group = new HashSet<>();

        for(int i = 0;i <= n;i++){
            parent[i] = i;
        }
    }

    int find(int x){
        if(parent[x] == x){
            return x;
        }

        parent[x] = find(parent[x]);
        return parent[x];
    }

    void union(int a, int b){
        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB){
            return;
        }

        parent[rootB] = rootA;

    }

    int getSize(){
        for(int i = 1;i < parent.length;i++){
            group.add(find(i));
        }
        return group.size();
    }

}
public class OpticExpansion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int m = sc.nextInt();
        if(m == 0){
            System.out.print(n-1);
            return;
        }

        DSU d = new DSU(n);
        int[][] fiber = new int[m][2];
        for(int i = 0;i < m;i++){
            fiber[i][0] = sc.nextInt();
            fiber[i][1] = sc.nextInt();
        }

        for(int[] f : fiber){
            d.union(f[0], f[1]);
        }

        System.out.print(d.getSize()-1);
    }
}
