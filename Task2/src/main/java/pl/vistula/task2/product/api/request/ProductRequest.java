package pl.vistula.task2.product.api.request;

/**
 * Data Transfer Object (DTO) for incoming product requests.
 * This class represents the JSON structure expected when creating
 * or updating a product via the REST API.
 */
public class ProductRequest {

    private String name;
    private Double price;

    /**
     * Default constructor.
     */
    public ProductRequest() {
    }

    /**
     * Constructor with parameters.
     * @param name Product name
     * @param price Product price
     */
    public ProductRequest(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    // Getters and Setters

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

