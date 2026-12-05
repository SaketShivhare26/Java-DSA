import java.util.Scanner;


// In this question we have used Contribution technique to find sum of all subarays we can use other methods also like prefix sum and carry forward approach
// But Contribution Technique is the most optimised solution for this question as TC is O(n) 
// SC is O(1)



// Here we are using a formula to find count of subarray which is (i+1) * (n-i)

public class SumOfAllSubarrays {
    public static void main(String args[]) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int n = scn.nextInt();
        System.out.println("You entered " + n);

        // Initialising array
        int[] arr = new int[n];
        System.out.println("Enter the elements of array: ");

        // Taking input of array element and storing
        for (int i = 0; i < n; i++) {
            arr[i] = scn.nextInt();
        }

        // Now we will write code to find the sum of sub arrays
        int totalSum = 0;
        for (int i = 0; i < n; i++) {
            // Now we will store the freq of subbarray using the Contribution technique
            int freq = (i + 1) * (n - i);
            totalSum += (freq * arr[i]);
        }
        System.out.println("Total Subarray Sum is " + totalSum);

    }
}
