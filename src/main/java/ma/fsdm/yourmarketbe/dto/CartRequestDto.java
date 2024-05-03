package ma.fsdm.yourmarketbe.dto;

public class CartRequestDto {

    private Long idUser;
    private Long idProduct;

    public CartRequestDto(Long idUser, Long idProduct) {
        this.idUser = idUser;
        this.idProduct = idProduct;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public Long getIdProduct() {
        return idProduct;
    }

    public void setIdProduct(Long idProduct) {
        this.idProduct = idProduct;
    }

}
