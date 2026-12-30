import java.util.*;
class FuelMission {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        long k = input.nextInt();

        long[] checkPoints = new long[n];
        for(int i = 0;i < n;i++){
            checkPoints[i] = input.nextInt();
        }

        //[4,2,1,3,2] and k which represent the amount of fuel the vehicle has say k = 7
        //find the maximum amount  of check points the vehicle can travel without exceeding the fuel

        //obviously this is a straight forward sliding window

        int max = -1;

        int left = 0;
        long runningFuel = 0;
        for(int right = 0;right < n;right++){
            runningFuel += checkPoints[right];

            while(runningFuel > k){
                runningFuel -= checkPoints[left];
                left++;

            }
            max = Math.max(max, right - left +1);

        }

        System.out.print(max);
    }
}

/*
In the year 2045, the government of NeoCity has introduced a smart emergency transportation system. The city has several emergency vehicles that travel between different locations to help people during accidents, medical emergencies, and natural disasters.

Every vehicle has a limited fuel capacity. The transportation department has divided the city's main highway into multiple consecutive checkpoints. At each checkpoint, an emergency vehicle may need to spend a certain amount of fuel to pass through it.

A vehicle starts its journey from the first checkpoint and must travel through a continuous section of the highway.

The transportation manager wants to identify the longest possible section of the highway that a vehicle can travel through without exceeding its available fuel.

For example, suppose the fuel consumption at different checkpoints is [4, 2, 1, 3, 2]. If the vehicle has 7 units of fuel, it can travel through the first three checkpoints because their total consumption is 7. However, including the fourth checkpoint would increase the total consumption to 10.

The vehicle cannot skip a checkpoint because the highway must be travelled continuously.

The manager wants to make the best use of the available fuel so that emergency vehicles can cover the maximum number of consecutive checkpoints.

Your task is to help the transportation department calculate the maximum number of consecutive checkpoints that can be covered without exceeding the given fuel capacity.
Problem Rules & Constraints
Given an array representing fuel consumption at each checkpoint and an integer K representing the available fuel.
Find the maximum length of a continuous subarray whose sum is less than or equal to K.
A continuous subarray means that its elements must appear next to each other in the original array.
All fuel consumption values are positive integers.
If no non-empty subarray satisfies the condition, print 0.
 */