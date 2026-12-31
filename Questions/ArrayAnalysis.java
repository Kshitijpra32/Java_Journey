/*Take an array of integers and print the largest number, the second largest, 
and how many even numbers it has. Do it without sorting the array.*/

import java.util.*;

public class ArrayAnalysis {
    public static void main(String[] args) {
      int[] arr ={2,3,1,7,5,6,8};
    
      int max = arr[0];
      int min = arr[0];
      int first = Integer.MIN_VALUE;
      int second = Integer.MIN_VALUE;
      int count = 0;

// Minimum & Maximum
      for(int num : arr) {
        if (num > max) max = num;
        if (num < min) min = num;
// Second Largest        
        if (num > first){
          second = first;
          first =  num;
        } else if (num > second && num != first){
          second = num;
        }
      }
      for(int i=0; i < arr.length; i++){
        if (arr[i] % 2 == 0) count++;
      }
      System.out.println("The Largest Number from the array: "+ max);
      System.out.println("The Smallest Number from the array: "+ min);
      System.out.println("The Second Largest Number from the array: "+ second);
      System.out.println("The even number count from the array is: "+ count);
    }
}