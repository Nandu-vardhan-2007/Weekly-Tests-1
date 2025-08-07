//Question-3
// You're given two matrices  
//  mat1 is of dimensions M x N 
//  mat2 is of dimensions P x Q 
// Find out the absolute difference between the X and Y, where 
//  X is the sum of all the even numbers present in mat1 
//  Y is the sum of all the odd numbers present in mat2 
// Input Format 
//  First line of input contains two integers denoting M, N 
//  Next M lines contain N elements in each line denoting the elements of mat1 
//  Next line contains two integers denoting P, Q 
//  Next P lines contain Q elements in each line denoting the elements of mat2 
// Output Format 
//  Print the output according to the description 
// Constraints 
//  1 <= M, N, P, Q <= 50 
//  1 <= mat1[i][j], mat2[i][j] <= 1000 
// Sample Testcase 1 
// Testcase Input 
// 2 3 10 12 11 13 15 16 3 2 9 14 16 12 11 10 
// Testcase Output 
// 18 
// Sample Testcase 2 
// Testcase Input 
// 2 2 3 5 7 9 2 2 4 6 8 2 
// Testcase Output 
// 0

//CODE:

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
          Scanner read = new Scanner(System.in); 
        // reading the dimensions of matrix 1 
        int m = read.nextInt(); 
        int n = read.nextInt(); 
 
        // taking sum1 to maintain the even elements sum of mat1 
        int sum1 = 0; 
 
        /* just reading the values (but not storing in a matrix) 
           since we can simply compute the value 
           read is even or odd on a fly 
        */ 
        for (int i = 0; i < m; i++) { 
            for (int j = 0; j < n; j++) { 
                int x = read.nextInt(); 
                // Adding the value to sum1, if it's even 
                if (x % 2 == 0) { 
                    sum1 += x; 
                } 
            } 
        } 
 
        // Reading the dimensions of matrix 2 
        int p = read.nextInt(); 
        int q = read.nextInt(); 
 
        // Taking sum2 to 0 to maintain the odd elements sum of mat2 
        int sum2 = 0; 
 
        /* just reading the values (but not storing in a matrix) 
           since we can simply compute the value 
           read is even or odd on a fly 
        */ 
        for (int i = 0; i < p; i++) { 
            for (int j = 0; j < q; j++) { 
                int y = read.nextInt(); 
                if (y % 2 != 0) { 
                    // adding y to sum2, if it's odd 
                    sum2 += y; 
                } 
            } 
        } 
 
        // Printing absolute difference 
        System.out.println(Math.abs(sum1 - sum2));
    }
}
