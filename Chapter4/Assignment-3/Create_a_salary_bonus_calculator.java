import java.util.Scanner;

class Create_a_salary_bonus_calculator{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

        double bonus;

        if (salary > 100000) {
            bonus = salary * 20 / 100;
        }
        else if (salary > 50000) {
            bonus = salary * 10 / 100;
        }
        else if (salary > 25000) {
            bonus = salary * 5 / 100;
        }
        else {
            bonus = 0;
        }

        System.out.println("Salary: Rs. " + salary);
        System.out.println("Bonus: Rs. " + bonus);
        System.out.println("Total Salary: Rs. " + (salary + bonus));

        sc.close();
    }
}