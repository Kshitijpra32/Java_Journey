import java.util.Scanner;

public class Operator{
  public static void main(String[] args){
    System.out.println("Write the value of a:");
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    System.out.println("Write the value of b:");
    Scanner sc1 = new Scanner(System.in);
    int b = sc1.nextInt();

      // Arithemetic Operators
    System.out.println("Addition of a and b is:"+ (a + b));
    System.out.println("Subtraction of a and b is:"+ (a - b));
    System.out.println("Multiplication of a and b is:"+ (a * b));
    System.out.println("Division of a and b is:"+ (a / b));
    System.out.println("Modulus of a and b is:"+ (a % b));
    
      // Comparsion Operators( == , < , > , <= , >= , != )
    System.out.println("Is the Numbers are Equal: "+ (a == b));
    System.out.println("Is a is lesse than b: "+ (a < b));
    System.out.println("Is a greater than b: " + (a > b));
    System.out.println("Is a lesser than or equals to b: "+ (a <= b));
    System.out.println("Is a greater than or equals to b: "+ (a >= b));
    System.out.println("Is a not equals to b: "+ (a != b));

    sc.close();

    sc1.close();
    }
}