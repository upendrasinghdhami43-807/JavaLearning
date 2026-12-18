import java.util.Scanner;

public class Employee {
    String name;
    long salary;

    public Employee(String name, long salary) {
        this.name = name;
        this.salary = salary;
    }

    public void display() {
        System.out.println("Employee name is : " + name);
        System.out.println("Employee salary is : " + salary);
    }

    public void promote(long increment) {
        this.salary += increment;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee name: ");
        String inputName = sc.nextLine();

        System.out.print("Enter Employee salary: ");
        long inputSalary = sc.nextLong();

        Employee obj = new Employee(inputName, inputSalary);

        obj.display();
        
        sc.close();
    }
}
