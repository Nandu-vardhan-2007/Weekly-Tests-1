//Question-7
// You're given a number N. Check if it's positive, negative or zero 
// Input Format 
//  Only line of input contains an integer N 
// Output Format 
//  Print output according to the description 
// Constraints 
//  -10^18 <= N < = 10^18 
// Sample Testcase 1 
// Testcase Input 
// 45 
// Testcase Output 
// 45 is Positive 
// Sample Testcase 2 
// Testcase Input -16 
// Testcase Output -16 is Negative 
// Sample Testcase 3 
// Testcase Input 
// 0 
// Testcase Output 
// 0 is Zero 

//CODE:

import java.util.Scanner;

public class Q7 {
      public static void main(String[] args) { 
        Scanner read = new Scanner(System.in); 
 
        // Reading value of n using nextLong() since the input can be upto 10^18 
        long n = read.nextLong(); 
 
        // Checking using if-else if-else 
        if (n > 0) { 
            System.out.println(n + " is Positive"); 
        } else if (n < 0) { 
            System.out.println(n + " is Negative"); 
        } else { 
            System.out.println(n + " is Zero"); 
        } 
    } 
}
