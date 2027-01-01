/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bubblesort;

/**
 *
 * @author sayyam
 */
public class BubbleSort {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Sorting b = new Sorting();
        
        int[] a= new int[10];
        a[0] = 9;
        a[1] = 8;
        a[2] = 5;
        a[3] = 3;
        a[4] = 1;
        a[5] = 2;
        a[6] = 4;
        a[7] = 6;
        a[8] = 10;
        a[9] = 7;
        
        for(int i = 0; i < a.length; i++){
            System.out.print(a[i] + " ");
            
        }
        System.out.println();
        
        b.selectionSort(a);
        
        for(int i = 0; i < a.length; i++){
            System.out.print(a[i] + " ");
        }
    }
    
}
