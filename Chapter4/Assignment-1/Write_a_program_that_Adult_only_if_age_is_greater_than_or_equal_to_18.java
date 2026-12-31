import java.util.Scanner;

public class Write_a_program_that_Adult_only_if_age_is_greater_than_or_equal_to_18{
  public static void main(String[] args){
    int Age;

    System.out.println("Enter your Age: ");
    Scanner sc =  new Scanner(System.in);
    Age = sc.nextInt();

    if(Age >= 18 ){
      System.out.println("You're Adult.");
    } else {
      System.out.println("You're not Adult.");
    }
    sc.close();

  }
}
