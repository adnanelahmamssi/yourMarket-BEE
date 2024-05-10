package ma.fsdm.yourmarketbe.dto;

import ma.fsdm.yourmarketbe.entity.Product;

import java.util.Base64;

public class ProductDto {

    private long id;
    private String code;
    private String name;
    private String description;
    private String price;
    private String quantity;
    private String cartQuantity;
    private int rating;

    private String category;

    private int categoryId;

    private String image;

    public ProductDto() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCartQuantity() {
        return cartQuantity;
    }

    public void setCartQuantity(String cartQuantity) {
        this.cartQuantity = cartQuantity;
    }

    private static String fromByteToBase64(byte[] bytes) {
        if (bytes == null) {
            return null;
        }
        return String.format("data:image/jpg;base64,%s", Base64.getEncoder().encodeToString(bytes));
    }

    private static byte[] fromBase64String(String base64String) {
        if (base64String == null) {
            return null;
        }
        return Base64.getDecoder().decode(base64String);
    }

    public static ProductDto productToProductDto(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setCode(product.getCode());
        productDto.setDescription(product.getDescription());
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setQuantity(product.getQuantity());
        productDto.setRating(product.getRating());
        productDto.setCategory(product.getCategory().getName());
        productDto.setCategoryId(product.getCategory().getId());
        productDto.setImage(fromByteToBase64(product.getImage()));
        return productDto;
    }

    public static ProductDto productToProductDto(Product product, String cartProductQuantity) {
        ProductDto productDto = productToProductDto(product);
        productDto.setCartQuantity(cartProductQuantity);
        return productDto;
    }

    public static Product productDtoToProduct(ProductDto productDto) {
        Product product = new Product();
        product.setCode(productDto.getCode());
        product.setDescription(productDto.getDescription());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setQuantity(productDto.getQuantity());
        product.setRating(productDto.getRating());
        if (productDto.getImage() != null) {
            product.setImage(fromBase64String(productDto.getImage().replace("data:image/jpg;base64,", "")));
        }
        if (productDto.getId() != 0) {
            product.setId(productDto.getId());
        }
        return product;
    }

}
