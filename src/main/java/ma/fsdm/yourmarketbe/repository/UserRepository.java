package ma.fsdm.yourmarketbe.repository;

import ma.fsdm.yourmarketbe.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Utilisateur, Integer> {

    Utilisateur findUserByUserName(String userName);
}
