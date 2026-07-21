package order_management_api.CustomExceptions;

public class UnauthorizedOrderException extends RuntimeException {

    public UnauthorizedOrderException(String message) {
        super(message);
    }
}
