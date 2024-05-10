package ma.fsdm.yourmarketbe.service;

import ma.fsdm.yourmarketbe.dto.LoginDto;
import ma.fsdm.yourmarketbe.dto.UtilisateurDto;
import ma.fsdm.yourmarketbe.entity.Utilisateur;
import ma.fsdm.yourmarketbe.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    UserDetailsService userDetailsService;

    public Utilisateur registerNewUserAccount(Utilisateur utilisateur) {
        final String encoded = passwordEncoder.encode(utilisateur.getPassword());
        utilisateur.setPassword(encoded);
        return userRepository.save(utilisateur);
    }

    public boolean exists(Utilisateur user) {
        return userRepository.exists(Example.of(user));
    }

    public UserDetails loginUser(LoginDto loginDto) {
        final UserDetails userDetails = userDetailsService.loadUserByUsername(loginDto.getLogin());
        if (!passwordEncoder.matches(loginDto.getPassword(), userDetails.getPassword())) {
            throw new RuntimeException("Incorrect password");
        }
        return userDetails;
    }

    public void register(LoginDto loginDto) {
        loginDto.setPassword(passwordEncoder.encode(loginDto.getPassword()));
        userRepository.save(LoginDto.toEntity(loginDto));
    }

    public UtilisateurDto getUserInfos() {
        return (UtilisateurDto) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }


}
