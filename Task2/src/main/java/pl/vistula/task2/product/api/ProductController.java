package pl.vistula.task2.product.api;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.vistula.task2.product.api.request.ProductRequest;
import pl.vistula.task2.product.api.response.ProductResponse;
import pl.vistula.task2.product.service.ProductService;

import java.util.List;

/**
 * REST Controller for handling product-related HTTP requests.
 * 
 * @RestController is a combination of @Controller and @ResponseBody,
 * meaning that all methods return data directly serialized to JSON.
 * 
 * @RequestMapping("/api/products") sets the base URL path for all
 * endpoints in this controller.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    /**
     * Constructor injection of ProductService.
     * Spring will automatically inject the service implementation.
     * 
     * @param productService Service for product business logic
     */
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Creates a new product.
     * HTTP Method: POST
     * URL: /api/products
     * 
     * @param productRequest JSON body containing product data
     * @return ResponseEntity with created product and 201 CREATED status
     */
    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest productRequest) {
        ProductResponse response = productService.create(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Retrieves a product by ID.
     * HTTP Method: GET
     * URL: /api/products/{id}
     * 
     * @param id Product ID from URL path
     * @return ResponseEntity with product data and 200 OK status
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(@PathVariable Long id) {
        ProductResponse response = productService.findById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Retrieves all products.
     * HTTP Method: GET
     * URL: /api/products
     * 
     * @return ResponseEntity with list of all products and 200 OK status
     */
    @GetMapping
    public ResponseEntity<List<ProductResponse>> findAll() {
        List<ProductResponse> responses = productService.findAll();
        return ResponseEntity.ok(responses);
    }

    /**
     * Updates an existing product.
     * HTTP Method: PUT
     * URL: /api/products/{id}
     * 
     * @param id Product ID from URL path
     * @param productRequest JSON body containing updated product data
     * @return ResponseEntity with updated product and 200 OK status
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable Long id,
            @RequestBody ProductRequest productRequest) {
        ProductResponse response = productService.update(id, productRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Deletes a product by ID.
     * HTTP Method: DELETE
     * URL: /api/products/{id}
     * 
     * @param id Product ID from URL path
     * @return ResponseEntity with 204 NO CONTENT status
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

