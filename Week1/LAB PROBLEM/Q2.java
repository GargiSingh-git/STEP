import java.util.*;

public class Q2 {

    // (b) Method to find length of a string without using length()
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count); // will throw exception when index out of range
                count++;
            }
        } catch (IndexOutOfBoundsException e) {
            // stop when string ends
        }
        return count;
    }

    // (c) Method to split text into words without using split()
    public static String[] customSplit(String text) {
        int length = findLength(text);

        // count words
        int wordCount = 0;
        boolean inWord = false;
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) != ' ' && !inWord) {
                wordCount++;
                inWord = true;
            } else if (text.charAt(i) == ' ') {
                inWord = false;
            }
        }

        // store words
        String[] words = new String[wordCount];
        int start = -1, index = 0;
        for (int i = 0; i <= length; i++) {
            if (i < length && text.charAt(i) != ' ') {
                if (start == -1) start = i;
            } else {
                if (start != -1) {
                    words[index++] = text.substring(start, i);
                    start = -1;
                }
            }
        }
        return words;
    }

    // (d) Compare two arrays
    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    // (e) Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String text = sc.nextLine();

        String[] custom = customSplit(text);
        String[] builtIn = text.split(" "); // built-in method

        System.out.println("Custom split result: " + Arrays.toString(custom));
        System.out.println("Built-in split result: " + Arrays.toString(builtIn));
        System.out.println("Arrays are equal: " + compareArrays(custom, builtIn));

        sc.close();
    }
}
