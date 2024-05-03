package ma.fsdm.yourmarketbe.repository;

import ma.fsdm.yourmarketbe.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    Cart findCartByUtilisateur_Id(Long id);
}
