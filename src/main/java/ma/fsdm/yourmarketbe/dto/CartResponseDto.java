package ma.fsdm.yourmarketbe.dto;

import ma.fsdm.yourmarketbe.entity.Cart;
import ma.fsdm.yourmarketbe.entity.Product;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public static CartResponseDto cartToDto(Cart cart){
        List<ProductDto> productDtos = cart.getProducts().stream().map(cartProduct -> ProductDto.productToProductDto(cartProduct.getProduct())).toList();
        return new CartResponseDto(productDtos);
    }
}
