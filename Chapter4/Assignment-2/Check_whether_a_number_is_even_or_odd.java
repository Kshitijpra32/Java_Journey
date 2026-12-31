import java.util.Scanner;

public class Check_whether_a_number_is_even_or_odd {
  public static void main(String[] args){
    int Number;

    System.out.println("Write a number to check weather it's even or odd: ");
    Scanner sc = new Scanner(System.in);
    Number = sc.nextInt();

    if(Number % 2 == 0 ){
      System.out.println("It is an Even Number.");
    } else {
      System.out.println("It is odd Number.");
    }
sc.close();

  }
}
