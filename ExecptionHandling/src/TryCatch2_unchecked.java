public class TryCatch2_unchecked {
    static void main(String[] args) {
    try{
        String lang = "Java";
        System.out.println(lang.charAt(10));
    }
    catch (StringIndexOutOfBoundsException e)
    {
        System.out.println("Invalid Char Index position.....!!!");
    }
        System.out.println("Program Completed");
    }
}

