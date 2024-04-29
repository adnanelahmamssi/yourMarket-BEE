package ma.fsdm.yourmarketbe.controller;

import ma.fsdm.yourmarketbe.dto.ProductDto;
import ma.fsdm.yourmarketbe.entity.Product;
import ma.fsdm.yourmarketbe.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/findAll")
    public List<ProductDto> getAllProducts(){
        return productService.getAllProducts();
    }

    @PostMapping("/add")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void addProduct(@RequestBody ProductDto productDto){
        productService.addProduct(productDto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public void deleteProduct(@PathVariable("id") Integer id){
        productService.deleteProduct(id);
    }
}
