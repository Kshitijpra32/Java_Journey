import java.util.*;

public class ArrayOperations {
    public static void main(String[] args) {
      int[] arr = {4, -2, 9, 0, -7, 6};
      int sum = 0;
      int count = 0;
// Sum of the elements
      for(int num : arr){
        sum += num;
      }
// Count of the Negative Number
      for(int num : arr){
        if(num < 0 ) {
          count ++ ;
        }
      }
// Array in reverse order
      for(int left = 0 , right = arr.length - 1; left < right; left++ , right--){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
      }
      System.out.println("The Sum of the elements is: "+ sum);
      System.out.println("The Count of the Negative number is: "+ count);
      System.out.println("The Array in Reverse order: "+ Arrays.toString(arr));
    }
}