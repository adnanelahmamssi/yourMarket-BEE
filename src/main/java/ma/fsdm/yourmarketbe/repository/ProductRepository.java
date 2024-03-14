package ma.fsdm.yourmarketbe.repository;

import ma.fsdm.yourmarketbe.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {

    private List<Product> products = new ArrayList<>();


    public List<Product> getAllProducts(){
        return products;
    }
    public void addProduct(Product product){
        products.add(product);
    }
    public void removeProduct(Product productToRemove){
        products = products.stream().filter(p->p.getId()!=productToRemove.getId()).toList();

//        for (Product p : products) {
//            if(p.getId()==productToRemove.getId()){
//                products.remove(productToRemove);
//            }
//        }
    }

}
