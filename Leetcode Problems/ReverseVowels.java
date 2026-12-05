/*
Question - Reverse Vowels in String - Leetcode #345
Given a string s, reverse only all the vowels in the string and return it.

The vowels are 'a', 'e', 'i', 'o', and 'u', and they can appear in both lower and upper cases, more than once.
 */

public class ReverseVowels {

    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();
        String vowels = "aeiouAEIOU";

        for (int i = 0, j = arr.length - 1; i < j;) {

            if (vowels.indexOf(arr[i]) == -1) {
                i++;
            }
            else if (vowels.indexOf(arr[j]) == -1) {
                j--;
            }
            else {
                // Swap vowels
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
            }
        }

        return new String(arr);
    }

    public static void main(String[] args) {

        ReverseVowels obj = new ReverseVowels();

        String s = "leetcode";

        System.out.println("Original String: " + s);
        System.out.println("Reversed Vowels: " + obj.reverseVowels(s));
    }
}