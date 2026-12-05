package Scaler.Codes;

import java.util.Scanner;

public class PrefixSum {

    
    public static void main(String args[])
    {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the array size: ");
        int n = scn.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of array");
        for(int i = 0; i < n; i++)
        {
            arr[i] = scn.nextInt();
        }

        int [] pSum = new int[n];
        pSum[0] = arr[0];

        for(int i = 1; i < n; i++)
        {
            pSum[i] = pSum[i-1] + arr[i];
        }
        

        for(int i = 0; i < n; i++)
        {
            System.out.println("Sum till " + i + "th index " + pSum[i]);
        }


    }

}
