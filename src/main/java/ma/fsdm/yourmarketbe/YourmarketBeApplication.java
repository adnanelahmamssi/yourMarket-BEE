package ma.fsdm.yourmarketbe;

import ma.fsdm.yourmarketbe.entity.Category;
import ma.fsdm.yourmarketbe.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class YourmarketBeApplication implements CommandLineRunner {

    @Autowired
    CategoryService categoryService;

    public static void main(String[] args) {
        SpringApplication.run(YourmarketBeApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (!categoryService.exists()) {
            categoryService.addCategory(new Category("Tricots"));
            categoryService.addCategory(new Category("Survette"));
            categoryService.addCategory(new Category("Jeans"));
        }

    }
}
