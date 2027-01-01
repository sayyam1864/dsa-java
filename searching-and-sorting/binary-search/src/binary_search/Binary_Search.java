/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package binary_search;

/**
 *
 * @author sayyam
 */
public class Binary_Search {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11,12};
    Binary bs = new Binary();
    int target = 3;
    int result = bs.search(arr, 0, arr.length - 1, target);

    if (result != -1) {
        System.out.println("Target found at index: " + result);
    } else {
        System.out.println("Target not found.");
    }
    }
    
}
