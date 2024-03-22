package ma.fsdm.yourmarketbe.service;

import ma.fsdm.yourmarketbe.dto.ProductDto;
import ma.fsdm.yourmarketbe.entity.Product;
import ma.fsdm.yourmarketbe.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public void addProduct(Product product){
        productRepository.save(product);
    }
//    public void removeProduct(Product product){
//        productRepository.removeProduct(product);
//    }

    public List<ProductDto> getAllProducts(){
        return productRepository.findAll().stream().map(ProductDto::productToProductDto).toList();
    }


}
