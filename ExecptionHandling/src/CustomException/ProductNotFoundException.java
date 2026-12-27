package CustomException;

// Extending the behaviours from the parent class
public class ProductNotFoundException extends RuntimeException{
    ProductNotFoundException(String msg) // Parameterzied Constructor
    {
        // Super points to the Parent class content (Ex : Message)
        super(msg);
    }
}
