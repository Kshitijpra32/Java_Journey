import java.util.Scanner;

public class Check_whether_a_person_an_enter_an_amusement_park_Minimum_height_140_cm {
  public static void main(String[] args){
    double height;

    System.out.println("Write you're height: ");
    Scanner sc = new Scanner(System.in);
    height = sc.nextDouble();
    

    if(height >= 140.00){
      System.out.println("You can entered to the Amusement Park.");
    } else {
      System.out.println("You can't entered to the Amusement Park");
    }
    sc.close();
  }
}
