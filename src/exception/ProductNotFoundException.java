package exception;
public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(int id) {
        super("No product found with ID: " + id);
    }
}