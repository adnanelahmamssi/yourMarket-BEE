package ma.fsdm.yourmarketbe.entity;

import javax.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "YMT_CART_PRODUCT")
public class CartProduct {

    @EmbeddedId
    private CartProductId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("cartId")
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("productId")
    private Product product;

    @Column(name = "PRODUCT_CART_QUANTITY")
    private String quantity;

    public CartProduct() {
    }

    public CartProduct(Cart cart, Product product) {
        this.id= new CartProductId(cart.getId(),product.getId());
        this.cart = cart;
        this.product = product;
    }
    public CartProduct(Cart cart, Product product,String quantity) {
        this.id= new CartProductId(cart.getId(),product.getId());
        this.cart = cart;
        this.product = product;
        this.quantity = quantity;
    }

    public CartProductId getId() {
        return id;
    }

    public void setId(CartProductId id) {
        this.id = id;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CartProduct that = (CartProduct) o;
        return Objects.equals(cart, that.cart) && Objects.equals(product, that.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cart, product);
    }
}
