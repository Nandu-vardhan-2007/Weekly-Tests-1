//Question-8
// You're given a string S. Count how many vowels and consonants are present in the string 
// Input Format 
//  Only line of input contains a String S 
// Output Format 
//  Print the output according the description 
// Constraints 
//  1 <= len(S) <= 1000 
//  S consists of alphabets and spaces only 
// Sample Testcase 1 
// Testcase Input 
// Java is simPLE 
// Testcase Output 
// Vowel Count: 5 Consonant Count: 7 
// Sample Testcase 2 
// Testcase Input 
// qNR UDRP 
// Testcase Output 
// Vowel Count: 1 Consonant Count: 6

//CODE:

import java.util.Scanner;

public class Q8 {
     public static boolean isVowel(char ch) { 
        String vowels = "aeiouAEIOU"; // Creating all possible vowels as a string 
        /* 
         * Checking if given character can be found  
         * int the vowels string using indexOf() method 
         * If indexOf() method returns -1 
         * it means that the character is not found in vowels string 
     * and it’s not an vowel 
        */ 
        return vowels.indexOf(ch) == -1 ? false : true; 
    }

     public static void main(String[] args) { 
        Scanner read = new Scanner(System.in); 
 
        // Reading using nextLine(), since string can contain spaces too 
        String s = read.nextLine(); 
         
        // Initializing vowels and consonant variables to 0 
        int vowels, consonants; 
        vowels = consonants = 0; 
 
        // Running a for each loop on string 
        for (char ch: s.toCharArray()) { 
 
            // Using function to check if current character is vowel 
            if (isVowel(ch)) { 
                vowels++; 
            }  
            // Checking if the character is not a space to confirm that it's a consonant 
            else if (ch != ' ') { 
                consonants++; 
            } 
        } 
 
        // Printing result 
        System.out.println("Vowel Count: " + vowels); 
        System.out.println("Consonant Count: " + consonants); 
    }
}
