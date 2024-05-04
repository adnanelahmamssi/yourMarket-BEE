package ma.fsdm.yourmarketbe.service;

import ma.fsdm.yourmarketbe.dto.CategoryDto;
import ma.fsdm.yourmarketbe.entity.Category;
import ma.fsdm.yourmarketbe.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<CategoryDto> getAllCategories(){
        List<Category> categories = categoryRepository.findAll();
        return categories.stream().map(CategoryDto::categoryToCategoryDto).toList();
    }

    public boolean exists(){
        return categoryRepository.count()!=0;
    }

    public Category addCategory(Category category){
        return categoryRepository.save(category);
    }
    public void removeAll(){
        categoryRepository.deleteAll();
    }

}
