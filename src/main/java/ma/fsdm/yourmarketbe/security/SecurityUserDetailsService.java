package ma.fsdm.yourmarketbe.security;

import ma.fsdm.yourmarketbe.dto.UtilisateurDto;
import ma.fsdm.yourmarketbe.entity.Utilisateur;
import ma.fsdm.yourmarketbe.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Collections;

@Service
public class SecurityUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public SecurityUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String userName)
            throws UsernameNotFoundException {
        Utilisateur user = userRepository.findUserByUserName(userName);
        if(user==null){
            throw new RuntimeException("User not found");
        }
        GrantedAuthority authority = new SimpleGrantedAuthority(user.getProfile());

        final UtilisateurDto userDto = new UtilisateurDto(user.getUserName(),
                user.getPassword(),true,true,true,true,
                Collections.singletonList(authority),user.getProfile(),user.getId());
        return userDto;
    }


}
