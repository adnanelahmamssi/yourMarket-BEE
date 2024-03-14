package ma.fsdm.yourmarketbe.service;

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
        productRepository.addProduct(product);
    }
    public void removeProduct(Product product){
        productRepository.removeProduct(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.getAllProducts();
    }


}
