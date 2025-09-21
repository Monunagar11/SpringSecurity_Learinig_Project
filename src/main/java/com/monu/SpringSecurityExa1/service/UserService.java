package com.monu.SpringSecurityExa1.service;

import com.monu.SpringSecurityExa1.model.User;
import com.monu.SpringSecurityExa1.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepo repo;

    @Autowired
   private JWTservice jwTservice;

    @Autowired
    AuthenticationManager authenticate;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public User register(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public String verify(User user) {
        try {
            Authentication authentication = authenticate.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

            if (authentication.isAuthenticated())
                return jwTservice.genrateToken(user.getUsername());
        }
        catch (AuthenticationException exception){
            return "fail " + exception.getMessage();
        }
        return "Fail";
    }

}
