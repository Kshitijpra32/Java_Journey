// Check whether a number is positive.

import java.util.Scanner;

public class Check_whether_a_number_is_positive{
  public static void main(String[] args){
    int num;

    System.out.println("Write a Number to Check weather it is Postive or Negative: ");
    Scanner sc = new Scanner(System.in);
    num = sc.nextInt();


    if(num > 0){
      System.out.println("Positive Number");
    } 
    else if(num == 0){
      System.out.println("Not a Positive or Negative");
    }
    else {
      System.out.println("Negative Number");
    }

    sc.close();

  }

}