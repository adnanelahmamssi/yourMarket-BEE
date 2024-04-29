package ma.fsdm.yourmarketbe;

import ma.fsdm.yourmarketbe.common.YMTProfile;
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
            categoryService.addCategory(new Category("Chemises"));
            categoryService.addCategory(new Category("T-shirts"));
            categoryService.addCategory(new Category("Polos"));
            categoryService.addCategory(new Category("Pantalons"));
            categoryService.addCategory(new Category("Shorts"));
            categoryService.addCategory(new Category("Jupes"));
            categoryService.addCategory(new Category("Robes"));
            categoryService.addCategory(new Category("Vestes"));
            categoryService.addCategory(new Category("Manteaux"));
            categoryService.addCategory(new Category("Costumes"));
            categoryService.addCategory(new Category("Tenues de sport"));
            categoryService.addCategory(new Category("Tenues de soirée"));
            categoryService.addCategory(new Category("Sous-vêtements"));
            categoryService.addCategory(new Category("Pyjamas"));
            categoryService.addCategory(new Category("Maillots de bain"));
            categoryService.addCategory(new Category("Vêtements pour bébés et enfants"));
            categoryService.addCategory(new Category("Accessoires (ceintures, cravates, chapeaux, etc.)"));
            categoryService.addCategory(new Category("Chaussures"));
        }
        Utilisateur admin = new Utilisateur();
        admin.setUserName("ymt-admin");
        admin.setProfile(YMTProfile.ROLE_ADMIN);

        Utilisateur mlahkim = new Utilisateur();
        mlahkim.setUserName("mlahkim");
        mlahkim.setProfile(YMTProfile.ROLE_CLIENT);

        Utilisateur alahmamssi = new Utilisateur();
        alahmamssi.setUserName("alahmamssi");
        alahmamssi.setProfile(YMTProfile.ROLE_CLIENT);

        if(!userService.exists(admin)){
            admin.setPassword("123456");
            userService.registerNewUserAccount(admin);
        }

        if(!userService.exists(mlahkim)){
            mlahkim.setPassword("123456");
            userService.registerNewUserAccount(mlahkim);
        }
        if(!userService.exists(alahmamssi)){
            alahmamssi.setPassword("123456");
            userService.registerNewUserAccount(alahmamssi);
        }

    }
}
