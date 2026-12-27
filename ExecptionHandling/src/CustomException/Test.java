package CustomException;

public class Test {
    public static void main(String[] args) {
        System.out.println("----------------Program Started----------------");
        ProductServices services = new ProductServices(); // Object Creation

        try
        {
            // Risky code with the Product Details
            services.findProduct(101,"Shirt","Available");
        }

        // Excepttion handled with the Customized Message in ProductNotFoundException(file / Class)
        catch (ProductNotFoundException e)
        {
            // Prints the Msg
            // First it goes to ProductNotFoundException Class
            // Than to the Product services Class (Where the msg is customized)
            System.out.println(e.getMessage());
        }
        finally {
            // Prints this line no matter the Exception occured or not...!!!!
            System.out.println("----------------Program Completed----------------");
        }

    }
}
