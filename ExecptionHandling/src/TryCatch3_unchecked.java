import java.util.InputMismatchException;
import java.util.Scanner;
public class TryCatch3_unchecked {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try
        {
            System.out.println("Enter your Age : ");
            int age = sc.nextInt();
            System.out.println("Age = "+ age);
        } catch (InputMismatchException e) {
            System.out.println("Please Enter the Valid Age (Only in numbers).....!!!!");
        }
    }
}
