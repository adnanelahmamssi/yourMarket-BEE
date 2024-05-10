package ma.fsdm.yourmarketbe.dto;

import ma.fsdm.yourmarketbe.common.YMTProfile;
import ma.fsdm.yourmarketbe.entity.Utilisateur;

public class LoginDto {

    private String login;
    private String password;

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static Utilisateur toEntity(LoginDto loginDto){
        Utilisateur utilisateur= new Utilisateur();
        utilisateur.setUserName(loginDto.getLogin());
        utilisateur.setPassword(loginDto.getPassword());
        utilisateur.setProfile(YMTProfile.ROLE_CLIENT);
        return utilisateur;
    }
}
