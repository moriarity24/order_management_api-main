package order_management_api.CustomExceptions;

public class OrderNotFoundException extends RuntimeException{

    public OrderNotFoundException(String message)
    {
        super(message);
    }
    
}
