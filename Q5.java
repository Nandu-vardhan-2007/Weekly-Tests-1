//Question-5
// You're given an array A of N integers. Find out how many array elements are strictly smaller than both of it's neighbors. Also print the sum of such 
// elements. 
// Note that you shouldn't count the elements at extreme ends of array, since they won't be having BOTH the neighbors. 
// Example: 
// if A = [10, 3, 9, 14, 11, 16] 
// Here, we only have 2 elements that are strictly smaller than both of it's neighbors, those are 
//  3, smaller than 10 and 9 
//  11 smaller than 14 and 16 
// So the answer is 2 (Two elements) and 14 (Sum of 3 + 11) 
// Input Format 
//  First line of input contains an integer N 
//  Second line of input contains N space seperated integers 
// Output Format 
//  Print the result according to the description 
// Constraints 
//  3 <= N <= 1000 
//  -10000 <= A[i] <= 1000 
// Sample Testcase 1 
// Testcase Input 
// 6 10 3 9 14 11 16 
// Testcase Output 
// 2 14 
// Sample Testcase 2 
// Testcase Input 
// 3 4 3 6 
// Testcase Output 
// 1 3 
// Sample Testcase 3 
// Testcase Input 
// 3 4 5 6 
// Testcase Output 
// 0 0 

//CODE:

import java.util.Scanner;

public class Q5 {
     public static void main(String[] args) { 
        Scanner read = new Scanner(System.in); 
 
        // Reading the length of array 
        int n = read.nextInt(); 
 
        // Declaring an array of n integers 
        int[] arr = new int[n]; 
 
        // Reading array elements 
        for (int i = 0; i < n; i++) { 
            arr[i] = read.nextInt(); 
        } 
 
        // Setting the count and sum to 0 initially 
        int count = 0; 
        int sum = 0; 
 
        /* Running a loop on array from index 1 to (lastindex - 1) only 
           Since there won't any left neighbor for 0 index element 
           there wont' be any right neighbor for lastindexed element 
           we are excluding both in the calculation 
        */ 
        for (int i = 1; i < n - 1; i++) { 
            /* For every arr[i], checking if it's smaller than both 
               element at (i - 1) index (left neighbor) 
               element at (i + 1) index (right neighbor) 
            */ 
            if (arr[i] < arr[i + 1] && arr[i] < arr[i - 1]) { 
                // incremeting count 
                count++; 
                // adding such element to sum 
                sum += arr[i]; 
            } 
        } 
        // Printing outputs 
        System.out.println(count); 
        System.out.println(sum); 
    }
}
