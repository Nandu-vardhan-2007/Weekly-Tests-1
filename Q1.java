//Question-1
// You're given a String S, consists of alphabets, digits and some special characters (?#@$) only. 
// Print the sorted (ascending) version of the string 
// Input Format 
//   -->Only line of input contains a string S 
// Output Format 
//   -->Print the sorted string 
// Constraints 
//   -->1 < len(s) <= 1000 
// Sample Testcase 1 
// Testcase Input 
//   -->java 
// Testcase Output 
//   -->aajv 
// Sample Testcase 2 
// Testcase Input 
//   -->JavA@1994 
// Testcase Output 
//   -->1499@AJav 
 
//CODE:
import java.util.Arrays;
import java.util.Scanner;
public class Q1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Reading the String
        String s = sc.next();

        //Converting the string to char Array to avail sorting
        char[] ch = s.toCharArray();

        //Sorting the character array using Arrays.sort(); -->Add package import java.util.Arrays;
        Arrays.sort(ch);

        //Converting the character Array back into a Strig to display as Output
        System.out.println(new String(ch));
        
        sc.close();
    }
}