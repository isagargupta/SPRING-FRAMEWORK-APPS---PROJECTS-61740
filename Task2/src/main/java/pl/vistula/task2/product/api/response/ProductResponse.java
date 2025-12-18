package pl.vistula.task2.product.api.response;

/**
 * Data Transfer Object (DTO) for outgoing product responses.
 * This class represents the JSON structure returned when retrieving
 * product data via the REST API.
 */
public class ProductResponse {

    private Long id;
    private String name;
    private Double price;

    /**
     * Default constructor.
     */
    public ProductResponse() {
    }

    /**
     * Constructor with all parameters.
     * @param id Product ID
     * @param name Product name
     * @param price Product price
     */
    public ProductResponse(Long id, String name, Double price) {
        this.id = id;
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

