/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package binary_search;

/**
 *
 * @author sayyam
 */
public class Binary {

    public int search(int a[], int low, int high, int target) {
        if (low > high) { // Base case: target not found
            return -1;
        }

        int middle = low + (high - low) / 2; // Calculate the middle index

        if (a[middle] == target) { // Target found
            return middle;
        } else if (target < a[middle]) { // Target is in the left half
            return search(a, low, middle - 1, target);
        } else { // Target is in the right half
            return search(a, middle + 1, high, target);
        }
    }

}
