package pl.vistula.task2.product.service;

import org.springframework.stereotype.Service;
import pl.vistula.task2.product.api.request.ProductRequest;
import pl.vistula.task2.product.api.response.ProductResponse;
import pl.vistula.task2.product.domain.Product;
import pl.vistula.task2.product.repository.ProductRepository;
import pl.vistula.task2.product.support.ProductExceptionSupplier;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class containing business logic for product operations.
 * 
 * @Service annotation marks this class as a Spring service component,
 * which is a specialization of @Component. It indicates that this class
 * holds business logic and is a candidate for auto-detection.
 */
@Service
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * Constructor injection of ProductRepository.
     * Spring will automatically inject the repository implementation.
     * 
     * @param productRepository Repository for product data access
     */
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Creates a new product in the database.
     * 
     * @param productRequest Request containing product data
     * @return Response with the created product data including generated ID
     */
    public ProductResponse create(ProductRequest productRequest) {
        // Create new Product entity from request data
        Product product = new Product();
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        
        // Save to database - JPA will generate the ID
        Product savedProduct = productRepository.save(product);
        
        // Convert entity to response DTO
        return mapToResponse(savedProduct);
    }

    /**
     * Retrieves a product by its ID.
     * 
     * @param id Product ID to search for
     * @return Response with the found product data
     * @throws pl.vistula.task2.product.support.ProductNotFoundException if product not found
     */
    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        return mapToResponse(product);
    }

    /**
     * Retrieves all products from the database.
     * 
     * @return List of all products
     */
    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Updates an existing product.
     * 
     * @param id ID of the product to update
     * @param productRequest New product data
     * @return Response with the updated product data
     * @throws pl.vistula.task2.product.support.ProductNotFoundException if product not found
     */
    public ProductResponse update(Long id, ProductRequest productRequest) {
        // First, verify the product exists
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        
        // Update the product fields
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        
        // Save the updated product
        Product updatedProduct = productRepository.save(product);
        
        return mapToResponse(updatedProduct);
    }

    /**
     * Deletes a product by its ID.
     * 
     * @param id ID of the product to delete
     * @throws pl.vistula.task2.product.support.ProductNotFoundException if product not found
     */
    public void delete(Long id) {
        // First, verify the product exists
        Product product = productRepository.findById(id)
                .orElseThrow(ProductExceptionSupplier.productNotFound(id));
        
        // Delete the product
        productRepository.deleteById(product.getId());
    }

    /**
     * Helper method to convert Product entity to ProductResponse DTO.
     * 
     * @param product Product entity
     * @return ProductResponse DTO
     */
    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}

