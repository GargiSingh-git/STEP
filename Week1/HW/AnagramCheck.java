/* 
8. Write a program to check if two texts are anagrams and display the result
Hint =>
a. An anagram is a word or phrase formed by rearranging the same letters to form different
words or phrases,
b. Write a method to check if two texts are anagrams. The logic used here is as follows:
i. Check if the lengths of the two texts are equal
ii. Create an array to store the frequency of characters in the strings for the two text
iii. Find the frequency of characters in the two texts using the loop
iv. Compare the frequency of characters in the two texts. If the frequencies are not
equal, return false
c. In the main function take user inputs, call user-defined methods, and displays result.
*/
import java.util.Scanner;

public class AnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first text:");
        String text1 = sc.nextLine();
        System.out.println("Enter second text:");
        String text2 = sc.nextLine();
        if (isAnagram(text1, text2)) {
            System.out.println("The texts are anagrams.");
        } else {
            System.out.println("The texts are not anagrams.");
        }
    }

    public static boolean isAnagram(String text1, String text2) {
        if (getLength(text1) != getLength(text2)) return false;
        int[] freq1 = new int[256];
        int[] freq2 = new int[256];
        for (int i = 0; i < getLength(text1); i++) {
            freq1[text1.charAt(i)]++;
            freq2[text2.charAt(i)]++;
        }
        for (int i = 0; i < 256; i++) {
            if (freq1[i] != freq2[i]) return false;
        }
        return true;
    }

    public static int getLength(String text) {
        int length = 0;
        try {
            while (true) {
                text.charAt(length);
                length++;
            }
        } catch (Exception e) {
        }
        return length;
    }
}
