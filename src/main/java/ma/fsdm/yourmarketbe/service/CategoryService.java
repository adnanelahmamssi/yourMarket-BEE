package ma.fsdm.yourmarketbe.service;

import ma.fsdm.yourmarketbe.entity.Category;
import ma.fsdm.yourmarketbe.entity.Product;
import ma.fsdm.yourmarketbe.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories(){
        return categoryRepository.getAllCategories() ; }
}
