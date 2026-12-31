import java.util.Scanner;

public class Write_a_program_to_check_whether_a_number_is_divisible_by_5 {
  public static void main(String[] args){

    int num;
    System.out.println("Write a number to check it's divisible by 5 or not.");
    Scanner sc = new Scanner(System.in);
    num = sc.nextInt();

    if(num % 5 == 0){
      System.out.println("The Number is Divisible by 5");
    } else {
      System.out.println("The Number is not Divisible by 5");
    }
    sc.close();

  }
}
