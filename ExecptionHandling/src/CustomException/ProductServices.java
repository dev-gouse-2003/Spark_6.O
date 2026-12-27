package CustomException;

public class ProductServices {
    // Constructor with Some service details...
    void findProduct(int productId, String ProductName, String Stock)
    {
        // Condition with some service details....
        if (productId!=101 && ProductName!="Shirt" && Stock!="Available")
        {
            // If True : Throw an Custom Exception Message
            throw new ProductNotFoundException("Product Not Found");
        }
        // If False : Prints the Product found and its details
        System.out.println("Product Found");
        System.out.println("Product ID = "+productId + "\nProduct Name = "+ProductName + "\nStock Availability = "+Stock);
    }
}
