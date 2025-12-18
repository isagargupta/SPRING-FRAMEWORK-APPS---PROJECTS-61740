package pl.vistula.task2.product.support;

import java.util.function.Supplier;

/**
 * Utility class for providing exception suppliers for product operations.
 * This class helps with consistent error handling throughout the application.
 */
public class ProductExceptionSupplier {

    /**
     * Creates a supplier that provides a ProductNotFoundException
     * when a product with the given ID is not found.
     * 
     * @param id The ID of the product that was not found
     * @return Supplier that throws ProductNotFoundException
     */
    public static Supplier<ProductNotFoundException> productNotFound(Long id) {
        return () -> new ProductNotFoundException(id);
    }
}

