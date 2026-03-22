package com.pacasiano.test;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String register(String username, String email, String password) {

        // check if there is already a user with the username
        if (userRepository.existsByUsername(username)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username Already Used!");
        }

        User u = new User();
        u.setPassword(passwordEncoder.encode(password));
        u.setUsername(username);
        u.setEmail(email);
        userRepository.save(u);

        return "Successfully Registered";
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Username not found!"));

        if (!passwordEncoder.matches(password, user.getPassword())){
           throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Password!");
        }

//      Send JWT token here instead
        return user;
    }


}
