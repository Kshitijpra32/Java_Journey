import java.util.Scanner;

public class Write_a_program_to_check_whether_a_person_is_eligible_to_vote {
  public static void main(String[] args){
    int Age;

    System.out.println("Tell your Age to You are Eligible or not for Voting: ");
    Scanner sc = new Scanner(System.in);
    Age = sc.nextInt();

    if( Age >= 18 ){
      System.out.println("You are Eligible for Voting.");
    } else {
      System.out.println("You are not Eligible for Voting.");
    }
    sc.close();

  }
}
