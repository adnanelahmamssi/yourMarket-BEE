package ma.fsdm.yourmarketbe.service;

import ma.fsdm.yourmarketbe.dto.CartRequestDto;
import ma.fsdm.yourmarketbe.dto.CartResponseDto;
import ma.fsdm.yourmarketbe.entity.Cart;
import ma.fsdm.yourmarketbe.entity.CartProduct;
import ma.fsdm.yourmarketbe.entity.Product;
import ma.fsdm.yourmarketbe.repository.CartRepository;
import ma.fsdm.yourmarketbe.repository.ProductRepository;
import ma.fsdm.yourmarketbe.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;

    public void addToCart(CartRequestDto cartRequestDto) {
        Cart cart = cartRepository.findCartByUtilisateur_Id(cartRequestDto.getIdUser());
        if (cart == null) {
            cart = new Cart();
            cart.setUtilisateur(userRepository.findById(cartRequestDto.getIdUser()).get());
        } else {
            Product product = productRepository.findById(cartRequestDto.getIdProduct()).get();
            cart.getProducts().add(new CartProduct(cart, product));
        }
        cartRepository.save(cart);
    }


    public CartResponseDto getCartByUserId(Long id) {
        return CartResponseDto.cartToDto(cartRepository.findCartByUtilisateur_Id(id));
    }

    public void removeFromCart(Long idUser, Long idProduct) {
        Cart cart = cartRepository.findCartByUtilisateur_Id(idUser);
        if (cart != null) {
            Product product = productRepository.findById(idProduct).get();
            cart.getProducts().remove(new CartProduct(cart, product));
            cartRepository.save(cart);
        }
    }

    public void removeAllFromCart(Long idUser) {
        Cart cart = cartRepository.findCartByUtilisateur_Id(idUser);
        if (cart != null) {
            cart.getProducts().clear();
            cartRepository.save(cart);
        }
    }

    public void updateProductInCart(CartRequestDto cartRequestDto) {
        Cart cart = cartRepository.findCartByUtilisateur_Id(cartRequestDto.getIdUser());
        Product product = productRepository.findById(cartRequestDto.getIdProduct()).get();
        if(cartRequestDto.getQuantity()==null){
            cartRequestDto.setQuantity("1");
        }
        cart.getProducts().add(new CartProduct(cart, product, cartRequestDto.getQuantity()));
        cartRepository.save(cart);
    }
}
