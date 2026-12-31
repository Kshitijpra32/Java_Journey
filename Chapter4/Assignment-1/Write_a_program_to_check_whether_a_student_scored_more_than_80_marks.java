import java.util.Scanner;

public class Write_a_program_to_check_whether_a_student_scored_more_than_80_marks{
  public static void main(String[] args){
    int Marks;

    System.out.println("Enter your marks which you have scored: ");
    Scanner sc = new Scanner(System.in);
    Marks = sc.nextInt();

    if(Marks >= 80){
      System.out.println("Your Performance is Excellent in the Exam.");
    } else {
      System.out.println("Good, But you need Focus More.");
    }
    sc.close();
  }
}