//Create a simple text processor that combines all concepts learned.
import java.util.*;
public class TextProcessor {
    public static String cleanInput(String input) { 
        input = input.trim().replaceAll("\\s+", " "); 
        String[] words = input.split(" "); 
        StringBuilder sb = new StringBuilder(); 
        for (String word : words) { 
            if (word.length() > 0) { 
                sb.append(Character.toUpperCase(word.charAt(0))) 
                  .append(word.substring(1).toLowerCase()) 
                  .append(" "); 
            } 
        } 
        return sb.toString().trim(); 
    } 

    public static void analyzeText(String text) { 
        String[] words = text.split("\\s+"); 
        int wordCount = words.length; 
        int sentenceCount = text.split("[.!?]").length; 
        int charCount = text.replace(" ", "").length(); 
        String longestWord = ""; 
        Map<Character, Integer> charFreq = new HashMap<>(); 
        for (String word : words) { 
            if (word.length() > longestWord.length()) { 
                longestWord = word; 
            } 
            for (char c : word.toCharArray()) { 
                c = Character.toLowerCase(c);
                charFreq.put(c, charFreq.getOrDefault(c, 0) + 1);
            } 
        } 
        char mostCommonChar = ' ';
        int maxFreq = 0; 
        for (Map.Entry<Character, Integer> entry : charFreq.entrySet()) { 
            if (entry.getValue() > maxFreq) { 
                maxFreq = entry.getValue(); 
                mostCommonChar = entry.getKey(); 
            } 
        } 

        System.out.println("Words: " + wordCount); 
        System.out.println("Sentences: " + sentenceCount); 
        System.out.println("Characters (no spaces): " + charCount); 
        System.out.println("Longest word: " + longestWord); 
        System.out.println("Most common character: " + mostCommonChar); 
    } 

    public static String[] getWordsSorted(String text) { 
        text = text.replaceAll("[^a-zA-Z ]", ""); 
        String[] words = text.split("\\s+"); 
        Arrays.sort(words, String.CASE_INSENSITIVE_ORDER); 
        return words; 
    } 

    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in); 
        System.out.println("=== TEXT PROCESSOR ==="); 
        System.out.print("Enter a paragraph: "); 
        String paragraph = scanner.nextLine();
        paragraph = cleanInput(paragraph); 
        analyzeText(paragraph); 
        String[] sortedWords = getWordsSorted(paragraph); 
        System.out.println("\nWords in alphabetical order:"); 
        for (String word : sortedWords) { 
            System.out.println(word);
        } 
        System.out.print("\nSearch for a word: "); 
        String search = scanner.nextLine(); 
        boolean found = false;
        for (String word : sortedWords) { 
            if (word.equalsIgnoreCase(search)) { 
                found = true; 
                break; 
            } 
        } 
        if (found) { 
            System.out.println("Word found!"); 
        } else { 
            System.out.println("Word not found."); 
        } 
        scanner.close(); 
    } 
}  