package Scaler.Codes;

public class ReverseArray {
    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int size = arr.length;
        /* 
        for(int i = size - 1; i >= 0; i--)
        {
            System.out.print(arr[i] + " ");
        } 
        */
        int i = 0;
        int j = size - 1;
        while(i<=j)
        {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int k = 0; k < size; k++)
        {
            System.out.print(arr[k] + " ");
        }
        

    }
    
}
