import java.util.*;
public class CircularEnergyRotation {
    public static void rotate(int[] nums, int l, int r){
        int s = l, e = r;

        while(s < e){
            int temp = nums[s];
            nums[s] = nums[e];
            nums[e] = temp;
            s++;
            e--;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] energy = new int[n];

        for(int i = 0;i < n;i++){
            energy[i] = sc.nextInt();
        }

        //intuition
        //0 1 2 3 4 5 6
        //1 2 3 4 5 6 7 ->
        //4 3 2 1 7 6 5 ->
        //5 6 7 1 2 3 4
        rotate(energy, 0, n-k-1);
        rotate(energy, n-k, n-1);
        rotate(energy, 0, n-1);

        System.out.print(Arrays.toString(energy));
    }
}
