package ma.fsdm.yourmarketbe.repository;

import ma.fsdm.yourmarketbe.entity.Category;
import ma.fsdm.yourmarketbe.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class CategoryRepository {
    private List<Category> categories = new ArrayList<>();
    public CategoryRepository(){
        categories.add(new Category("Jeans"));
        categories.add(new Category("Tricot"));
        categories.add(new Category("Survette"));}

    public List<Category> getAllCategories(){
        return categories;
    }
}
