//Question-4
// You are invited to play a placement game on a string. 
// Initially you will be given a string S that of length N contains alphabets only. 
// Next you will be given an integer Q followed by Q pairs where each pair will be in the form of (x, ch) 
// Here  
//  x, is an integer denoting a valid index of string S 
//  ch, is a character 
// Your task is replace the the character at xth index in S with ch. 
// After processing all the queries on string S, print the final version of S. 
// For instance if  
//  N = 5 
//  S = "hello" 
//  Q = 2 
// o (2, #) is the first pair 
// o (4, p) is the second fir 
// That means we have to replace 
//  2nd index character (I) in "hello" with # 
//  4th index character (o) in "hello" with p 
// So the final answer will be hel#p 
// Input Format 
//  First line of input contains an integer N, denoting length of string 
//  Second line contains a String S, consisting of alphabets only 
//  Third line of input contains another integer, denoting Q 
//  Next Q lines contains a integer (x) and a character (ch) pair in each line 
// Output Format 
//  Print the output according to the description 
// Constraints 
//  1 <= N <= 100 
//  S initially contains English alphabets only 
//  1 <= Q <= 100 
//  0 <= x < len(S) 
//  ch can be an alphabet, or a digit, or any of these #$@!? 
// Sample Testcase 1 
// Testcase Input 
// 5 hello 2 2 # 4 p 
// Testcase Output 
// he#lp 
// Sample Testcase 2 
// Testcase Input 
// 12 JamEsGoSLinG 5 11 ? 10 @ 0 D 1 # 10 9 
// Testcase Output 
// D#mEsGoSLi9? 

//CODE:
import java.util.Scanner;

public class Q4 {
     public static void main(String[] args) { 
        Scanner read = new Scanner(System.in); 
         
        // Reading length of the string 
        int n = read.nextInt(); 
 
        // Reading the string 
        String s = read.next(); 
 
        // Converting the string into character array to make modifications 
        char[] arr = s.toCharArray(); 
 
        // Reading Q value 
        int q = read.nextInt(); 
 
        // Running the loop for Q times to take pairs of (x, ch) 
        for (int i = 0; i < q; i++) { 
            // Taking the values of x (index) and ch (character to replace) 
            int x = read.nextInt(); 
            char ch = read.next().charAt(0); 
 
            // Replacing arr[x] with ch (i.e., replaceing the xth index in char array with new character) 
            arr[x] = ch; 
        } 
 
        // Converting the character array back into string to print the output 
        System.out.println(new String(arr)); 
    }
}
