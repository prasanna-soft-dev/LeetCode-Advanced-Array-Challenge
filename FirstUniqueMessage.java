import java.util.*;
public class FirstUniqueMessage {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //code

        int n = sc.nextInt();
        String msg = sc.next();

        Map<Character, Integer> freq = new HashMap<>();
        Queue<Character> q = new LinkedList<>();

        StringBuilder sb = new StringBuilder();
        for(int i = 0;i < n;i++){
            char c = msg.charAt(i);

            freq.put(c, freq.getOrDefault(c, 0)+1);
            if(freq.get(c) == 1 ){
                q.offer(c);
            }

            if(!q.isEmpty()){
                while(freq.containsKey(q.peek()) && freq.get(q.peek()) > 1){
                    q.poll();
                }

                if(q.isEmpty()){
                    sb.append('#');
                }else{
                    sb.append(q.peek());
                }
            }else{
                sb.append('#');
            }
        }

        System.out.print(sb.toString());
    }
}
