package ma.fsdm.yourmarketbe.controller;

import ma.fsdm.yourmarketbe.dto.CategoryDto;
import ma.fsdm.yourmarketbe.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {
    @Autowired
    CategoryService categoryService;

    @GetMapping("/findAll")
    public List<CategoryDto> getAllCategories(){
        return categoryService.getAllCategories();
    }
}
