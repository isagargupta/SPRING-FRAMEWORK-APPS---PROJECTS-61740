package pl.vistula.task2.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.vistula.task2.product.domain.Product;

/**
 * Repository interface for Product entity.
 * 
 * By extending JpaRepository, this interface inherits several methods for
 * working with Product persistence, including methods for saving, deleting,
 * and finding Product entities.
 * 
 * JpaRepository<Product, Long> means:
 * - Product: the entity type this repository manages
 * - Long: the type of the entity's primary key
 * 
 * Spring Data JPA will automatically create an implementation of this
 * interface at runtime, providing all the standard CRUD operations.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // No additional methods needed - JpaRepository provides:
    // save(), findById(), findAll(), deleteById(), etc.
}

