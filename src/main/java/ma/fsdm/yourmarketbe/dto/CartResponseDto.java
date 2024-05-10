package ma.fsdm.yourmarketbe.dto;

import ma.fsdm.yourmarketbe.entity.Cart;

import java.util.ArrayList;
import java.util.List;

public class CartResponseDto {

    private List<ProductDto> products = new ArrayList<>();

    public CartResponseDto(List<ProductDto> products) {
        this.products = products;
    }

    public List<ProductDto> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDto> products) {
        this.products = products;
    }

    public static CartResponseDto cartToDto(Cart cart) {
        List<ProductDto> productDtos = new ArrayList<>();
        if (cart != null) {
            productDtos = cart.getProducts().stream().map(cartProduct -> ProductDto.productToProductDto(cartProduct.getProduct(),cartProduct.getQuantity())).toList();

        }
        return new CartResponseDto(productDtos);
    }
}
