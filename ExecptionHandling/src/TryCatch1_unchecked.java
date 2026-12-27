public class TryCatch1_unchecked {
   public static void main(String[] args) {

       try
       {
           int res = 10/0;
       }
       catch (ArithmeticException e) {

           System.out.println("Invalid Division...!!!!");
           e.printStackTrace();
           System.out.println(e.getMessage());
       }

       System.out.println("Program Completed...!!!!");

    }
}
