import java.util.Scanner;

class Create_a_program_that_classifies_a_person_age {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 0 && age <= 12) {
            System.out.println("Category: Child");
        }
        else if (age >= 13 && age <= 19) {
            System.out.println("Category: Teenager");
        }
        else if (age >= 20 && age <= 59) {
            System.out.println("Category: Adult");
        }
        else if (age >= 60) {
            System.out.println("Category: Senior Citizen");
        }
        else {
            System.out.println("Invalid Age!");
        }

        sc.close();
    }
}

