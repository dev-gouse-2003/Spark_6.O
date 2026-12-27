package Inheritance;

public class Test {
    static void main(String[] args) {
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        Employee emp3 = new Employee();
        System.out.println("---------------------------------------------");
        emp1.name="Mohammed Gouse";
        emp1.id=57;
        emp1.role="Developer";
        System.out.println("Employee ID : "+emp1.id);
        System.out.println("Employee Name : "+emp1.name);
        System.out.println("Employee Role : "+emp1.role);
        System.out.println("---------------------------------------------");

        emp2.name="Abhishek Kadam";
        emp2.id=5;
        emp2.role="Ethical Hacker";
        System.out.println("Employee ID : "+emp2.id);
        System.out.println("Employee Name : "+emp2.name);
        System.out.println("Employee Role : "+emp2.role);
        System.out.println("---------------------------------------------");

        emp3.name="Shreyas Mulangi";
        emp3.id=92;
        emp3.role="Data Analytics";
        System.out.println("Employee ID : "+emp3.id);
        System.out.println("Employee Name : "+emp3.name);
        System.out.println("Employee Role : "+emp3.role);
        System.out.println("---------------------------------------------");


    }
}
