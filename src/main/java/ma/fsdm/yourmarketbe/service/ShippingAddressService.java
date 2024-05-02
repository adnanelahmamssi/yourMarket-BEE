package ma.fsdm.yourmarketbe.service;

import ma.fsdm.yourmarketbe.dto.ShippingAddressDto;
import ma.fsdm.yourmarketbe.entity.ShippingAddress;
import ma.fsdm.yourmarketbe.entity.Utilisateur;
import ma.fsdm.yourmarketbe.repository.ShippingAddressRepository;
import ma.fsdm.yourmarketbe.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ShippingAddressService {

    @Autowired
    ShippingAddressRepository shippingAddressRepository;
    @Autowired
    UserRepository userRepository;

    public void updateShippingAddress(ShippingAddressDto shippingAddressDto) {
        Utilisateur utilisateur = userRepository.findById(shippingAddressDto.getUserId()).get();
        ShippingAddress oldShippingAddress = shippingAddressRepository.findByUtilisateur_Id(shippingAddressDto.getUserId());
        ShippingAddress toSave;
        if (oldShippingAddress == null) {
            toSave = ShippingAddressDto.toEntity(shippingAddressDto, new ShippingAddress(), utilisateur);
        } else {
            toSave = ShippingAddressDto.toEntity(shippingAddressDto, oldShippingAddress, utilisateur);
        }
        shippingAddressRepository.save(toSave);
    }

    public ShippingAddressDto getShippingAddress(Long idUser) {
        ShippingAddress shippingAddress = shippingAddressRepository.findByUtilisateur_Id(idUser);
        return ShippingAddressDto.toDto(shippingAddress);
    }
}
