package order_management_api.CustomExceptions;

public class ProductNotFoundException extends RuntimeException {
    
    public ProductNotFoundException(String Message)
    {
        super(Message);
    }
}
