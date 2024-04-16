package ma.fsdm.yourmarketbe.controller;

import ma.fsdm.yourmarketbe.dto.UtilisateurDto;
import ma.fsdm.yourmarketbe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*")

public class UserController {

    @Autowired
    UserService userService;

    @GetMapping(value = "/infos")
    public ResponseEntity<UtilisateurDto> userInfos() {
        final UtilisateurDto userInfos = userService.getUserInfos();
        return new ResponseEntity<>(userInfos, HttpStatus.OK);
    }
}
