import java.util.Scanner;

class Student_Result_Management_System{
  public static void main(String[] args){

    Scanner sc =  new Scanner(System.in);

    System.out.print("Enter a Name of Student: ");
    String name = sc.nextLine();

    System.out.print("English: ");
    int english = sc.nextInt();
    
    System.out.print("Hindi: ");
    int hindi = sc.nextInt();

    System.out.print("Maths: ");
    int maths = sc.nextInt();

    System.out.print("Science: ");
    int science = sc.nextInt();

    System.out.print("Sports: ");
    int sports = sc.nextInt();

    int total_marks = english + hindi + maths + science + sports ; 

    double percentage = (total_marks / 50.0 ) * 100;

    char grade ;
    String status;

    if(percentage >= 90) {
      grade = 'A';
      status = "Pass";
    } else if(percentage >= 75){
      grade = 'B';
      status = "Pass";
    } else if(percentage >= 50){
      grade = 'C';
      status = "Pass";
    } else if(percentage >= 35){
      grade = 'D';
      status = "Pass";
    } else {
      grade = 'F';
      status = "Fail";
    }

    int choice;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. View Result");
            System.out.println("2. View Grade");
            System.out.println("3. View Percentage");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nStudent Name: " + name);
                    System.out.println("Total Marks: " + total_marks + " / 50.0");
                    System.out.println("Result Status: " + status);
                    break;
                case 2:
                    System.out.println("\nGrade: " + grade);
                    break;
                case 3:
                    System.out.println("\nPercentage: " + percentage + "%");
                    break;
                case 4:
                    System.out.println("\nExiting Program. Thank you!");
                    break;
                default:
                    System.out.println("\nInvalid Choice! Please select between 1 and 4.");
            }
        } while (choice != 4);

        sc.close();
    }
}
