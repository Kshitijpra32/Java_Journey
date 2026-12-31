import java.util.Scanner;

public class Write_a_program_to_check_whether_a_student_has_passed_or_failed {
  public static void main(String[] args){
    int marks;

    System.out.println("Write your marks how much you have scored: ");
    Scanner sc =  new Scanner(System.in);
    marks = sc.nextInt();

    if(marks >=  40){
      System.out.println("You're Passed...");
    } else {
      System.out.println("You're Failed!!!!");
    }
    sc.close();
  }
}
