package ma.fsdm.yourmarketbe.repository;

import ma.fsdm.yourmarketbe.entity.Product;
import ma.fsdm.yourmarketbe.entity.ShippingAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShippingAddressRepository extends JpaRepository<ShippingAddress,Long> {

    ShippingAddress findByUtilisateur_Id(Long id);
}
