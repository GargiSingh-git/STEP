/* 
6. Write a program to find vowels and consonants in a string and display the character type -
Vowel, Consonant, or Not a Letter
Hint =>
a. Create a method to check if the character is a vowel or consonant and return the result.
The logic used here is as follows:
i. Convert the character to lowercase if it is an uppercase letter using the ASCII values
of the characters
ii. Check if the character is a vowel or consonant and return Vowel, Consonant, or Not
a Letter
b. Create a Method to find vowels and consonants in a string using charAt() method and
return the character and vowel or consonant in a 2D array
c. Create a Method to display the 2D Array of Strings in a Tabular Format
d. Finally, the main function takes user inputs, calls the user-defined methods, and displays
the result.
*/
import java.util.Scanner;

public class VowelConsonantAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String text = sc.nextLine();

        String[][] result = analyzeString(text);

        display2DArray(result);
    }

    public static String checkCharType(char c) {
        if (c >= 'A' && c <= 'Z') {
            c = (char)(c + 32); // convert uppercase to lowercase using ASCII
        }
        if (c >= 'a' && c <= 'z') {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }
        return "Not a Letter";
    }

    public static String[][] analyzeString(String text) {
        int len = text.length();
        String[][] arr = new String[len][2];
        for (int i = 0; i < len; i++) {
            char c = text.charAt(i);
            arr[i][0] = String.valueOf(c);
            arr[i][1] = checkCharType(c);
        }
        return arr;
    }

    public static void display2DArray(String[][] arr) {
        System.out.println("Character\tType");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i][0] + "\t\t" + arr[i][1]);
        }
    }
}
