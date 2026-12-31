import java.util.Scanner;

public class Compare_two_numbers_and_print_the_greater_number {
  public static void main(String[] args){

    System.out.println("A:");
    Scanner sc = new Scanner(System.in);
    double A = sc.nextDouble();

    System.out.println("B:");
    Scanner sc1 = new Scanner(System.in);
    double B = sc1.nextDouble();

    if( A > B ){
      System.out.println("The Greatest Number is A: "+ A );
    } else {
      System.out.println("The Greatest Number is B: "+ B );
    }
    sc.close();
    sc1.close();
  }
}
