package ma.fsdm.yourmarketbe.controller;

import ma.fsdm.yourmarketbe.dto.CartRequestDto;
import ma.fsdm.yourmarketbe.dto.CartResponseDto;
import ma.fsdm.yourmarketbe.dto.CategoryDto;
import ma.fsdm.yourmarketbe.entity.Cart;
import ma.fsdm.yourmarketbe.service.CartService;
import ma.fsdm.yourmarketbe.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    CartService cartService;

    @GetMapping("/{id}")
    public CartResponseDto getCartByUserId(@PathVariable Long id){
        return cartService.getCartByUserId(id);
    }
    @PostMapping("/add")
    public void addToCart(@RequestBody CartRequestDto cartRequestDto){
        cartService.addToCart(cartRequestDto);
    }
    @PostMapping("/update")
    public void updateProductInCart(@RequestBody CartRequestDto cartRequestDto){
        cartService.updateProductInCart(cartRequestDto);
    }
    @DeleteMapping("/{idUser}/{idProduct}")
    public void removeFromCart(@PathVariable Long idUser, @PathVariable Long idProduct){
        cartService.removeFromCart(idUser,idProduct);
    }
    @DeleteMapping("/{idUser}")
    public void removeFromCart(@PathVariable Long idUser){
        cartService.removeAllFromCart(idUser);
    }
}
