import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LostTransaction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the array size and target sum
        int n = sc.nextInt();
        long k = sc.nextLong();

        // Store the frequency of previously encountered prefix sums
        Map<Long, Long> frequency = new HashMap<>();

        // An initial prefix sum of zero occurs once
        frequency.put(0L, 1L);

        long prefixSum = 0;
        long answer = 0;

        // Process each transaction
        for (int i = 0; i < n; i++) {
            long num = sc.nextLong();

            // Update the running prefix sum
            prefixSum += num;

            // Find the previous prefix sum needed to form K
            long required = prefixSum - k;

            // Add all subarrays ending here with sum K
            answer += frequency.getOrDefault(required, 0L);

            // Store the current prefix sum frequency
            frequency.put(
                    prefixSum,
                    frequency.getOrDefault(prefixSum, 0L) + 1
            );
        }

        // Print the total number of valid subarrays
        System.out.println(answer);
        sc.close();
    }
}