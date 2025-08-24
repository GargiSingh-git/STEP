/* 1. Write a program to find and return the length of a string without using the length() method
Hint =>
a. Take user input using the Scanner next() method
b. Create a method to find and return a string's length without using the built-in length()
method. The logic for this is to use the infinite loop to count each character till the
charAt() method throws a runtime exception, handles the exception, and then return
the count
c. The main function calls the user-defined method as well as the built-in length() method
and displays the result
*/
import java.util.*;
public class LengthWithoutMethod { 
    public static int findLength(String s) { 
        int count = 0; 
        try {
            while (true) { 
                s.charAt(count); 
                count++; 
            } 
        } catch (Exception e) {} 
        return count; 
    } 

    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        System.out.print("Enter a string: "); 
        String input = sc.nextLine(); 
        System.out.println("Length (user method): " + findLength(input)); 
        System.out.println("Length (built-in): " + input.length()); 
        sc.close();
    } 
} 

 
