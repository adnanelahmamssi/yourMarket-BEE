package ma.fsdm.yourmarketbe;

import ma.fsdm.yourmarketbe.entity.Category;
import ma.fsdm.yourmarketbe.entity.Utilisateur;
import ma.fsdm.yourmarketbe.repository.UserRepository;
import ma.fsdm.yourmarketbe.service.CategoryService;
import ma.fsdm.yourmarketbe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Example;

@SpringBootApplication
public class YourmarketBeApplication implements CommandLineRunner {

    @Autowired
    CategoryService categoryService;
    @Autowired
    UserService userService;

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
        Utilisateur admin = new Utilisateur();
        admin.setUserName("ymt-admin");
        admin.setProfile("admin");
        if(!userService.exists(admin)){
            admin.setPassword("123456");
            userService.registerNewUserAccount(admin);
        }

    }
}
