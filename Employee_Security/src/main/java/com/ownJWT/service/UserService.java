
package com.ownJWT.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.ownJWT.Response.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ownJWT.Repo.UserRepository;
import com.ownJWT.Response.UserResponse;
import com.ownJWT.model.User;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // 1. Register a new user
    public User getResi(User user) throws Exception {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new Exception("Email is already registered");
        }

        if (userRepository.existsByPhone(user.getPhone())) {
            throw new Exception("Phone number already registered");
        }

        // Encrypt password using BCrypt
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        // SECURITY FIX:
        // Never trust the role received from the client.
        // Every public registration gets USER role.
        user.setRole("USER");

        return userRepository.save(user);
    }


    // 2. Fetch all users safely (without sensitive information)
    public List<UserResponse> getUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getPhone(),
                        user.getRole()
                ))
                .collect(Collectors.toList());
    }


    // 3. Load user for Spring Security authentication
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Optional<User> optionalUser =
                userRepository.findByEmail(email);

        if (optionalUser.isEmpty()) {
            throw new UsernameNotFoundException(
                    "User not found with email: " + email
            );
        }

        User user = optionalUser.get();

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                List.of(
                        new SimpleGrantedAuthority(
                                "ROLE_" + user.getRole()
                        )
                )
        );
    }
}
