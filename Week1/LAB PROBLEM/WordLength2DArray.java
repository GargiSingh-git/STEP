/*
3. Write a program to split the text into words and return the words along with their lengths in a
2D array
Hint =>
a. Take user input using the Scanner nextLine() method
b. Create a Method to split the text into words using the charAt() method without using the
String built-in split() method and return the words.
c. Create a method to find and return a string's length without using the length() method.
d. Create a method to take the word array and return a 2D String array of the word and its
corresponding length. Use String built-in function String.valueOf() to generate the String
value for the number
e. The main function calls the user-defined method and displays the result in a tabular
format. During display make sure to convert the length value from String to Integer and
then display
*/
import java.util.Scanner;

public class WordLength2DArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String text = sc.nextLine();

        String[] words = splitIntoWords(text);
        String[][] result = wordWithLength(words);

        System.out.println("Word\tLength");
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t" + Integer.valueOf(result[i][1]));
        }
    }

    public static String[] splitIntoWords(String text) {
        int len = stringLength(text);
        String[] temp = new String[len]; 
        int index = 0;
        String word = "";

        for (int i = 0; i < len; i++) {
            char c = text.charAt(i);
            if (c != ' ') {
                word += c;
            } else {
                if (!word.equals("")) {
                    temp[index++] = word;
                    word = "";
                }
            }
        }
        if (!word.equals("")) {
            temp[index++] = word;
        }

        String[] words = new String[index];
        for (int i = 0; i < index; i++) {
            words[i] = temp[i];
        }
        return words;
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

    public static String[][] wordWithLength(String[] words) {
        String[][] arr = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            arr[i][0] = words[i];
            arr[i][1] = String.valueOf(stringLength(words[i]));
        }
        return arr;
    }
}
