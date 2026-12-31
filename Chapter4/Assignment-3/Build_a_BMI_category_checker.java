import java.util.Scanner;

public class Build_a_BMI_category_checker {
  public static void main(String[] args){
    
    Scanner sc = new Scanner(System.in);

    System.out.print("Write your BMI to check your Category: ");
    double bmi = sc.nextDouble();

    if(bmi <= 18.5 ){
      System.out.println("You are Underweight");
    } else if(bmi < 0 ){
      System.out.println("Your BMI is Invalid!!!");
    } else if(bmi > 18.5 && bmi <= 24.9){
      System.out.println("You are Normal");
    } else if(bmi > 25.0 && bmi <= 29.9){
      System.out.println("Your are Overweight");
    } else {
      System.out.println("You are Obese");
    }

    sc.close();
  }
}
