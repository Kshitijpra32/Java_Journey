import java.util.Scanner;

public class Create_a_simple_calculator {
  public static void main(String[] args){

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a first number: ");
    int num1 = sc.nextInt();

    Scanner sc2 = new Scanner(System.in);

    System.out.print("Enter your Operator( + , - , * , / ): ");
    char Operator = sc2.next().charAt(0);


    Scanner sc1 = new Scanner(System.in);

    System.out.print("Enter a Second number: ");
    int num2 = sc1.nextInt();



    switch(Operator){
      case '+':
        System.out.println("Result: "+ (num1 + num2));
        break;
      case '-':
        System.out.println("Result: "+ (num1 - num2));
        break;
      case '*':
        System.out.println("Result: "+ (num1 * num2));
        break;
      case '/':
        if(num2 != 0){
        System.out.println("Result: "+ (num1 / num2));
        } else {
          System.out.println("Invalid Number!!!!!!");
        }
        break;
      default:
        System.out.println("Invalid Operator!!!");
    }


    sc.close();
    sc1.close();
    sc2.close();

  }
}
