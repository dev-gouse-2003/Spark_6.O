package Abstraction;

public class Test {
    static void main(String[] args) {
        vehicle v1 = new bike();
        vehicle v2 = new car();

        v1.start();
        System.out.println("----------------------------------");
        v2.start();
    }
}
