package pl.vistula.task2.product.support;

/**
 * Custom exception thrown when a product is not found in the database.
 * This exception is used for proper error handling and returning
 * meaningful error messages to the API consumer.
 */
public class ProductNotFoundException extends RuntimeException {

    /**
     * Constructor that creates an exception with a message including the product ID.
     * @param id The ID of the product that was not found
     */
    public ProductNotFoundException(Long id) {
        super("Product with id " + id + " not found");
    }
}

