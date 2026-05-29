/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tema4;

import java.util.Arrays;

/**
 *
 * @author mnedac
 */
public class claseArray {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        char[]cadena={'h','o','l','a'};
        System.out.println(Arrays.toString(cadena));
        int[]array={1,7,2,4};
        System.out.println(Arrays.toString(array));
        Arrays.sort(array);
        System.out.println(Arrays.toString(array));
        int[]array2=new int[8];
        Arrays.fill(array2, 4);
        System.out.println(Arrays.toString(array2));
        int[]arr1={1,2,3};
        int[]arr2={1,2,2};
        System.out.println(Arrays.equals(arr1,arr2));
        
        
    }
    
}
