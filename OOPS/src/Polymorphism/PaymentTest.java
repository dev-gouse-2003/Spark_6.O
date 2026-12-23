package Polymorphism;

class Payment{
    void pay()
    {
        System.out.println("Generic Payment....!!!");
    }
}
class upipayment extends Payment{
    void pay()
    {
        System.out.println("Payment Done by UPI...!!!");
    }

    void hello()
    {
        System.out.println("Hello Everyone");
    }
}
public class PaymentTest {
    static void main(String[] args) {
        Payment payment = new Payment();
        payment.pay();
        System.out.println("-----------------------");

        upipayment upi = new upipayment();
        upi.pay();
        System.out.println("------------------------");

        // Parent class can hold the child class objects
        Payment parent = new upipayment();
        parent.pay();


        // Explicitly converting Parent parent refrence to child refrence
        System.out.println("-------------------------");
        Payment parent1 = new upipayment();
        ((upipayment)parent1).hello();
    }

}
