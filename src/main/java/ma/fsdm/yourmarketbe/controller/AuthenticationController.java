package ma.fsdm.yourmarketbe.controller;

import ma.fsdm.yourmarketbe.dto.LoginDto;
import ma.fsdm.yourmarketbe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@CrossOrigin(origins = "*")
public class AuthenticationController {

    @Autowired
    UserService userService;

    @PostMapping(value = "/authenticate")
    public ResponseEntity<UserDetails> authenticate(@RequestBody LoginDto dto) {
        final UserDetails userDetails = userService.loginUser(dto);
        return new ResponseEntity<>(userDetails, HttpStatus.OK);
    }

    @PostMapping(value = "/register")
    public void register(@RequestBody LoginDto dto) {
        userService.register(dto);
    }

}
