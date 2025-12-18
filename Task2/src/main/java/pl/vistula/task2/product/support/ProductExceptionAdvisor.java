package pl.vistula.task2.product.support;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handler for product-related exceptions.
 * 
 * @RestControllerAdvice is a specialization of @ControllerAdvice
 * that automatically applies @ResponseBody to all methods.
 * It allows handling exceptions across the whole application.
 */
@RestControllerAdvice
public class ProductExceptionAdvisor {

    /**
     * Handles ProductNotFoundException and returns a 404 NOT FOUND response.
     * 
     * @param exception The caught ProductNotFoundException
     * @return Error message to be returned in the response body
     */
    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleProductNotFound(ProductNotFoundException exception) {
        return exception.getMessage();
    }
}

