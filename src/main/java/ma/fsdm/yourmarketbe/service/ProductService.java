package ma.fsdm.yourmarketbe.service;

import ma.fsdm.yourmarketbe.dto.ProductDto;
import ma.fsdm.yourmarketbe.entity.Category;
import ma.fsdm.yourmarketbe.entity.Product;
import ma.fsdm.yourmarketbe.repository.CategoryRepository;
import ma.fsdm.yourmarketbe.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;


    @Autowired
    private CategoryRepository categoryRepository;

    @Transactional
    public void addProduct(ProductDto productDto){
        Product product = ProductDto.productDtoToProduct(productDto);
        Category category = categoryRepository.findById(productDto.getCategoryId()).get();
        product.setCategory(category);
        productRepository.save(product);
    }

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }

    @Transactional
    public List<ProductDto> getAllProducts(){
        return productRepository.findAll().stream().map(ProductDto::productToProductDto).toList();
    }


}
