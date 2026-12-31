package Chapter4;
public class conditionals {
    public static void main(String[] args) {
        // int age = 20;

        // if (age >= 22) {
        // System.out.println("You can purcahse macbook");
        // }
        // else if(age == 21){
        // System.out.println("You can use linux");
        // }
        // else if (age == 19){

        // }
        // else if(age <15){

        // }
        // else{
        // System.out.println("You can't purcahse macbook");
        // }

        // String signal = "Gray";

        // if (signal.equals("Red")) {
        // System.out.println("Stop🛑");
        // } else if (signal.equals("Yellow")) {
        // System.out.println("Ready🟡");
        // } else if (signal.equals("Green")) {
        // System.out.println("Go🟢");
        // } else {
        // System.out.println("Invalid Signal");
        // }

        // * */ Example 1: Day of the Week

        int day = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                  System.out.println("Invalid Day number");
                 
        }
    }
}