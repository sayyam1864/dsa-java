/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package leetcode1;

import java.util.Scanner;

/**
 *
 * @author sayyam
 */
public class LeetCode1 {

    public static int NumberOfSteps(int num){
        int steps = 0;
        
        while(num > 0){
            if(num % 2 == 0){
                num /= 2;
            }
            else{
                num--;
            }
            steps++;
        }
        return steps;
    }
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int num;
        System.out.print("Enter a number: ");
        num = input.nextInt();
        
        System.out.println("Total number of steps are " + NumberOfSteps(num));
        
    }
    
}
