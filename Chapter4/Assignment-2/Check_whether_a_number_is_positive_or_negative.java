import java.util.Scanner;


public class Check_whether_a_number_is_positive_or_negative {
  public static void main(String[] args){

    int number;

    System.out.println("Enter a number to check the number is psoitive or negative: ");
    Scanner sc = new Scanner(System.in);
    number = sc.nextInt();

    if(number > 0){
      System.out.println("The Number is Positive....");
    } else {
      System.out.println("The Number is Negative.");
    }
    sc.close();
  }
}
