package pl.vistula.task2.product.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Product entity class representing a product in the database.
 * 
 * @Entity annotation marks this class as a JPA entity that will be mapped
 * to a database table. The 'name' attribute specifies the table name.
 */
@Entity(name = "products")
public class Product {

    /**
     * Primary key of the product.
     * @Id marks this field as the primary key.
     * @GeneratedValue indicates that the ID should be auto-generated.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Name of the product.
     */
    private String name;

    /**
     * Price of the product.
     */
    private Double price;

    /**
     * Default constructor required by JPA/Hibernate.
     */
    public Product() {
    }

    /**
     * Constructor with name parameter.
     * @param name Product name
     */
    public Product(String name) {
        this.name = name;
    }

    /**
     * Constructor with all fields except id.
     * @param name Product name
     * @param price Product price
     */
    public Product(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

