package ma.fsdm.yourmarketbe.controller;

import ma.fsdm.yourmarketbe.entity.Category;
import ma.fsdm.yourmarketbe.entity.Product;
import ma.fsdm.yourmarketbe.service.CategoryService;
import ma.fsdm.yourmarketbe.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin(origins = "*")
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @GetMapping("/findAll")
    public List<Category> getAllCategories(){
        return categoryService.getAllCategories();
    }
}
