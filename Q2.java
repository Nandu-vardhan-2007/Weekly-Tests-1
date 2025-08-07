//Question:
// You're given an array names of N strings.  
// 1. Sort the array 
// 2. Print a new string which is the concatenation of first letters of all the strings present in the names from last index to first index 
// Example: 
// If names = {"bob", "alice", "rock", "charlie"}, 
// After sorting the array of strings become {"alice", "bob", "charlie", "rock"}. 
// The concatenation of first letters of the strings present from last index to first index is rcba 
// Input Format 
//  First line of input contains an integer N 
//  Next N lines contains one string in each line 
// Output Format 
//  Print the output according to the description 
// Constraints 
//  1 <= N <= 1000 
//  names[i] contains is made up of English alphabets only 
//  1 <= len(names[i]) <= 20 
// Sample Testcase 1 
// Testcase Input 
// 4 alice rock bob charlie 
// Testcase Output 
// rcba 
// Sample Testcase 2 
// Testcase Input 
// 7 Java is the GOAT Of programming Language 
// Testcase Output 
// tpiOLJG

//CODE:

import java.util.Arrays;
import java.util.Scanner;
public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Reading thr n value
        int n = sc.nextInt();

        //Creating an array of n strings
        String[] arr = new String[n];

        //Reading n Strings from the user
        for(int i=0;i<n;i++){
            arr[i] = sc.next();
        }

       //Sorting the Strings using Arrays.sort
       Arrays.sort(arr);

       //Constructing the answer
       String ans = "";
       for(int i=arr.length-1;i>=0;i--){
        ans+=arr[i].charAt(0);
       }

       //Output
       System.out.println(ans);

       sc.close();
    }
}
