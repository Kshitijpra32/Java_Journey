import java.util.Scanner;

public class Build_a_weather_application {
  public static void main(String[] args){

    System.out.print("Enter you Temperture to know your Weather: ");
    Scanner sc = new Scanner(System.in);
    int tempt = sc.nextInt();

    if(tempt >= 35 ){
      System.out.println("It's Very Hot");
    } else if( tempt >= 25 && tempt < 35 ){
      System.out.println("It's Pleasant");
    } else if( tempt >= 15 && tempt <= 24){
      System.out.println("It's Cool");
    } else {
      System.out.println("It's Cold");
    }

    sc.close();
  }
}
