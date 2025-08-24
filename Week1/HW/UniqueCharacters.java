/*
2. Find unique characters in a string using the charAt() method and display the result
Hint =>
a. Create a Method to find the length of the text without using the String method length()
b. Create a method to Find unique characters in a string using the charAt() method and
return them as a 1D array. The logic used here is as follows:
i. Create an array to store the unique characters in the text. The size is the length of
the text
ii. Loops to Find the unique characters in the text. Find the unique characters in the text
using a nested loop. An outer loop iterates through each character and an inner loop
checks if the character is unique by comparing it with the previous characters. If the
character is unique, it is stored in the result array
iii. Create a new array to store the unique characters
c. Finally, the main function takes user inputs, calls the user-defined methods, and displays
the result.
*/
import java.util.Scanner;

public class UniqueCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String text = sc.nextLine();
        int len = stringLength(text);
        char[] unique = findUnique(text, len);
        System.out.println("Unique characters:");
        for (int i = 0; i < unique.length; i++) {
            System.out.print(unique[i] + " ");
        }
    }

    public static int stringLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }

    public static char[] findUnique(String text, int len) {
        char[] temp = new char[len];
        int index = 0;
        for (int i = 0; i < len; i++) {
            char c = text.charAt(i);
            boolean isUnique = true;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == c) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                temp[index++] = c;
            }
        }
        char[] result = new char[index];
        for (int i = 0; i < index; i++) {
            result[i] = temp[i];
        }
        return result;
    }
}
