package ma.fsdm.yourmarketbe.dto;

import ma.fsdm.yourmarketbe.entity.ShippingAddress;
import ma.fsdm.yourmarketbe.entity.Utilisateur;

public class ShippingAddressDto {
    private Long id;

    private String firstName;

    private String lastName;

    private String address;

    private String postalCode;

    private String city;

    private String email;

    private String phoneNumber;

    private Long userId;
    private Long cardNumber;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public static ShippingAddress toEntity(ShippingAddressDto shippingAddressDto, ShippingAddress shippingAddress, Utilisateur utilisateur) {
        shippingAddress.setEmail(shippingAddressDto.getEmail());
        shippingAddress.setCity(shippingAddressDto.getCity());
        shippingAddress.setUtilisateur(utilisateur);
        shippingAddress.setFirstName(shippingAddressDto.getFirstName());
        shippingAddress.setLastName(shippingAddressDto.getLastName());
        shippingAddress.setPhoneNumber(shippingAddressDto.getPhoneNumber());
        shippingAddress.setAddress(shippingAddressDto.getAddress());
        shippingAddress.setPostalCode(shippingAddressDto.getPostalCode());
        shippingAddress.setCardNumber(shippingAddressDto.getCardNumber());
        if (shippingAddressDto.getId() != null) {
            shippingAddress.setId(shippingAddressDto.getId());
        }
        return shippingAddress;
    }

    public static ShippingAddressDto toDto(ShippingAddress shippingAddress) {
        ShippingAddressDto shippingAddressDto = new ShippingAddressDto();

        shippingAddressDto.setEmail(shippingAddress.getEmail());
        shippingAddressDto.setCity(shippingAddress.getCity());
        shippingAddressDto.setUserId(shippingAddress.getUtilisateur().getId());
        shippingAddressDto.setFirstName(shippingAddress.getFirstName());
        shippingAddressDto.setLastName(shippingAddress.getLastName());
        shippingAddressDto.setPhoneNumber(shippingAddress.getPhoneNumber());
        shippingAddressDto.setAddress(shippingAddress.getAddress());
        shippingAddressDto.setPostalCode(shippingAddress.getPostalCode());
        shippingAddressDto.setCardNumber(shippingAddress.getCardNumber());
        return shippingAddressDto;
    }

    public Long getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(Long cardNumber) {
        this.cardNumber = cardNumber;
    }
}
